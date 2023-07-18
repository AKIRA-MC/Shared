package fr.rhodless.shared.server;

import com.google.common.collect.Sets;
import eu.cloudnetservice.driver.inject.InjectionLayer;
import eu.cloudnetservice.driver.provider.CloudServiceProvider;
import eu.cloudnetservice.driver.service.ServiceInfoSnapshot;
import fr.rhodless.shared.ClientAPI;
import fr.rhodless.shared.server.bukkit.BukkitServerType;
import fr.rhodless.shared.server.bukkit.lobby.ClientLobbyServerData;
import fr.rhodless.shared.server.bukkit.lobby.LobbyServerData;
import fr.rhodless.shared.server.protocol.send.SendPlayerPacket;
import fr.rhodless.shared.server.protocol.update.ServerDeletePacket;
import fr.rhodless.shared.server.protocol.update.ServerUpdatePacket;
import lombok.Getter;

import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Getter
public class ClientServerHandler implements ServerHandler {
    private final Map<String, ClientServerData> serversData = new ConcurrentHashMap<>();
    private final Map<UUID, String> networkPlayers = new ConcurrentHashMap<>();

    private final ServerUpdaterThread thread;
    private ServerUpdater serverUpdater;
    private boolean cloudNet;

    private final ClientAPI clientAPI;

    public ClientServerHandler(ClientAPI clientAPI) {
        this.clientAPI = clientAPI;
        this.thread = new ServerUpdaterThread(this);

        this.testCloudNet();
    }

    private void testCloudNet() {
        try {
            Class.forName("eu.cloudnetservice.driver.CloudNetVersion");

            cloudNet = true;
        } catch (ClassNotFoundException | NoClassDefFoundError ignored) {
            clientAPI.getLogger().severe("CloudNet module not found, disabling CloudNet support.");

            cloudNet = false;
        }
    }

    @Override
    public boolean isPlayerOnline(UUID uuid) {
        return networkPlayers.containsKey(uuid);
    }

    @Override
    public String getServerForPlayer(UUID uuid) {
        return networkPlayers.get(uuid);
    }

    @Override
    public void sendPlayer(UUID uuid, String serverId) {
        clientAPI.getProtocolHandler().sendPacket(new SendPlayerPacket(uuid, serverId));
    }

    @Override
    public void setServerUpdater(ServerUpdater serverUpdater) {
        this.serverUpdater = serverUpdater;
    }

    @Override
    public LobbyServerData createLobbyServerData(String id, String name, ServerType serverType, int port, int onlinePlayers, int maxPlayers, long lastUpdate, long firstUpdate, BukkitServerType bukkitServerType, Map<UUID, String> playersRank) {
        return new ClientLobbyServerData(id, name, serverType, port, onlinePlayers, maxPlayers, lastUpdate, firstUpdate, bukkitServerType, playersRank);
    }

    @Override
    public ServerUpdater getServerUpdater() {
        return serverUpdater;
    }

    @Override
    public Collection<ServerData> getServers() {
        return Collections.unmodifiableCollection(serversData.values());
    }

    @Override
    public void addServer(ServerData serverData) {
        this.serversData.put(serverData.getId(), (ClientServerData) serverData);
    }

    @Override
    public void removeServer(String id) {
        this.serversData.remove(id);
        clientAPI.getProtocolHandler().sendPacket(new ServerDeletePacket(id));
    }

    @Override
    public void removeServer(ServerData serverData) {
        this.removeServer(serverData.getId());
    }

    @Override
    public void updateServer(ServerData serverData) {
        this.addServer(serverData);
        clientAPI.getProtocolHandler().sendPacket(new ServerUpdatePacket((ClientServerData) serverData));
    }

    @Override
    public Collection<ServerData> getServers(ServerType serverType) {
        Collection<ServerData> serverData = Sets.newHashSet();

        for (ServerData server : serversData.values()) {
            if (server.getServerType() == serverType) {
                serverData.add(server);
            }
        }

        return serverData;
    }

    @Override
    public ServerData getServer(String id) {
        return serversData.get(id);
    }

    @Override
    public ServerData getServer(int port) {
        for (ServerData server : serversData.values()) {
            if (server.getPort() == port) {
                return server;
            }
        }

        return null;
    }

    @Override
    public String getServerId(int port) {
        if (!cloudNet) {
            throw new UnsupportedOperationException("CloudNet module not found, cannot get server id.");
        }

        for (ServiceInfoSnapshot runningService : InjectionLayer.ext().instance(CloudServiceProvider.class).runningServices()) {
            if (runningService.address().port() == port) {
                return runningService.name();
            }
        }

        return null;
    }
}
