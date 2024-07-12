package fr.akiramc.shared.server;

import com.google.common.collect.Sets;
import com.hazelcast.map.IMap;
import eu.cloudnetservice.driver.inject.InjectionLayer;
import eu.cloudnetservice.driver.provider.CloudServiceProvider;
import eu.cloudnetservice.driver.provider.ServiceTaskProvider;
import eu.cloudnetservice.driver.service.ServiceConfiguration;
import eu.cloudnetservice.driver.service.ServiceInfoSnapshot;
import eu.cloudnetservice.driver.service.ServiceTask;
import fr.akiramc.shared.ClientAPI;
import fr.akiramc.shared.server.bukkit.BukkitServerType;
import fr.akiramc.shared.server.bukkit.impl.game.ClientGameServerData;
import fr.akiramc.shared.server.bukkit.impl.game.GameServerData;
import fr.akiramc.shared.server.bukkit.impl.game.MiniGameGameMode;
import fr.akiramc.shared.server.bukkit.impl.game.MiniGameGameState;
import fr.akiramc.shared.server.bukkit.impl.lobby.ClientLobbyServerData;
import fr.akiramc.shared.server.bukkit.impl.lobby.LobbyServerData;
import fr.akiramc.shared.server.bukkit.impl.practice.ClientPracticeServerData;
import fr.akiramc.shared.server.bukkit.impl.practice.PracticeServerData;
import fr.akiramc.shared.server.bukkit.impl.uhc.*;
import fr.akiramc.shared.server.protocol.entityid.EntityIdChangePacket;
import fr.akiramc.shared.server.protocol.send.SendPlayerPacket;
import fr.akiramc.shared.server.protocol.update.ServerDeletePacket;
import fr.akiramc.shared.server.protocol.update.ServerUpdatePacket;
import lombok.Getter;
import lombok.Setter;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.BiConsumer;

@Getter
@Setter
public class ClientServerHandler implements ServerHandler {
    public static final String PICTURES_ENTITY_ID = "pictures";

    private final Map<String, ClientServerData> serversData = new ConcurrentHashMap<>();
    private final Map<UUID, String> networkPlayers = new ConcurrentHashMap<>();

    private final IMap<String, Integer> customData;
    private final IMap<UUID, Boolean> rawPrivateServers;

    private int currentPictureEntityId;

    private int port;

    private final ServerUpdaterThread thread;
    private final ClientAPI clientAPI;
    private ServerUpdater serverUpdater;
    private boolean cloudNet;
    private boolean stopped;

    public ClientServerHandler(int port, ClientAPI clientAPI) {
        this.port = port;
        this.clientAPI = clientAPI;
        this.thread = new ServerUpdaterThread(this);

        this.rawPrivateServers = clientAPI.getHazelcastHandler().getMap("privateServers");
        this.customData = clientAPI.getHazelcastHandler().getMap("customData");

        this.currentPictureEntityId = customData.getOrDefault(PICTURES_ENTITY_ID, 5_000);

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
    public void createServer(String templateName, boolean privateServer, BiConsumer<Integer, String> portAndNameConsumer) {
        if (!cloudNet) {
            throw new UnsupportedOperationException("CloudNet module not found, cannot create server.");
        }

        ServiceTaskProvider serviceTaskProvider = InjectionLayer.ext().instance(ServiceTaskProvider.class);
        ServiceTask serviceTask = serviceTaskProvider.serviceTask(templateName);
        if (serviceTask == null) {
            throw new IllegalArgumentException("ServiceTask " + templateName + " not found.");
        }

        ServiceConfiguration.builder(serviceTask).build().createNewServiceAsync().whenComplete((serviceCreateResult, throwable) -> {
            ServiceInfoSnapshot serviceInfo = serviceCreateResult.serviceInfo();
            serviceInfo.provider().startAsync();

            int port = serviceInfo.address().port();
            String serverName = serviceInfo.name();

            rawPrivateServers.putAsync(serviceInfo.serviceId().uniqueId(), privateServer);

            portAndNameConsumer.accept(port, serverName);
        });
    }

    @Override
    public void deleteServer(String serverName) throws IllegalArgumentException {
        if (!cloudNet) {
            throw new UnsupportedOperationException("CloudNet module not found, cannot delete server.");
        }

        ServiceInfoSnapshot serviceInfo = InjectionLayer.ext().instance(CloudServiceProvider.class).serviceByName(serverName);
        if (serviceInfo == null) {
            throw new IllegalArgumentException("Service " + serverName + " not found.");
        }

        serviceInfo.provider().stopAsync();
        serviceInfo.provider().deleteAsync();
    }

    @Override
    public boolean isPrivateServer(int port) {
        for (ServiceInfoSnapshot runningService : InjectionLayer.ext().instance(CloudServiceProvider.class).runningServices()) {
            if (runningService.address().port() == port) {
                return rawPrivateServers.containsKey(runningService.serviceId().uniqueId()) &&
                        rawPrivateServers.get(runningService.serviceId().uniqueId());
            }
        }

        return false;
    }

    @Override
    public boolean isPrivateServer(ServerData serverData) {
        return isPrivateServer(serverData.getPort());
    }

    @Override
    public void removeFromPrivateServers(int port) {
        for (ServiceInfoSnapshot runningService : InjectionLayer.ext().instance(CloudServiceProvider.class).runningServices()) {
            if (runningService.address().port() == port) {
                rawPrivateServers.removeAsync(runningService.serviceId().uniqueId());
                return;
            }
        }
    }

    @Override
    public LobbyServerData createLobbyServerData(String id, String name, String serverId, ServerType serverType, int port, int onlinePlayers,
                                                 int maxPlayers, long lastUpdate, long firstUpdate, BukkitServerType bukkitServerType,
                                                 Map<UUID, String> playersRank) {
        return new ClientLobbyServerData(id, name, serverId, serverType, port, onlinePlayers, maxPlayers, lastUpdate, firstUpdate,
                bukkitServerType, playersRank);
    }

    @Override
    public UHCServerData createUHCServerData(String id, String name, String serverId, ServerType serverType, int port, int onlinePlayers, int maxPlayers,
                                             long lastUpdate, long firstUpdate, BukkitServerType bukkitServerType, String customName,
                                             UHCGameMode gameMode, UHCStatus status, String hostName, UUID hostUniqueId, boolean spectator,
                                             int gameDuration, int timeUntilPvP, int timeUntilBorder, int borderSize, boolean whitelisted,
                                             boolean privateServer, List<String> whitelist, List<String> scenarios, List<UUID> players,
                                             Map<UUID, UHCBlacklist> blacklists) {
        Map<UUID, ClientUHCBlacklist> blacklistsMap = new HashMap<>();
        blacklists.forEach((uuid, uhcBlacklist) -> blacklistsMap.put(uuid, (ClientUHCBlacklist) uhcBlacklist));

        return new ClientUHCServerData(id, name, serverId, serverType, port, onlinePlayers, maxPlayers, lastUpdate, firstUpdate, bukkitServerType,
                customName, gameMode, status, hostName, hostUniqueId, spectator, gameDuration, timeUntilPvP, timeUntilBorder, borderSize,
                whitelisted, privateServer, whitelist, scenarios, players, blacklistsMap);
    }

    @Override
    public GameServerData createGameServerData(String id, String name, String serverId, ServerType serverType, int port, int onlinePlayers, int maxPlayers,
                                               long lastUpdate, long firstUpdate, BukkitServerType bukkitServerType,
                                               MiniGameGameMode gameMode, MiniGameGameState gameState, String hostName, UUID hostUniqueId,
                                               List<String> whitelist) {
        return new ClientGameServerData(id, name, serverId, serverType, port, onlinePlayers, maxPlayers, lastUpdate, firstUpdate, bukkitServerType,
                gameMode, gameState, hostName, hostUniqueId, whitelist);
    }

    @Override
    public PracticeServerData createPracticeServerData(String id, String name, String serverId, ServerType serverType, int port, int onlinePlayers,
                                                       int maxPlayers, long lastUpdate, long firstUpdate,
                                                       BukkitServerType bukkitServerType) {
        return new ClientPracticeServerData(id, name, serverId, serverType, port, onlinePlayers, maxPlayers, lastUpdate,
                firstUpdate, bukkitServerType);
    }

    @Override
    public ServerUpdater getServerUpdater() {
        return serverUpdater;
    }

    @Override
    public void setServerUpdater(ServerUpdater serverUpdater) {
        this.serverUpdater = serverUpdater;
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
    public void removeServer(int port) {
        for (ClientServerData value : this.serversData.values()) {
            if (value.getPort() == port) {
                this.removeServer(value.getId());
                break;
            }
        }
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

    public void handleNewPictureEntityId(int pictureEntityId) {
        this.currentPictureEntityId = pictureEntityId;

        customData.putAsync(PICTURES_ENTITY_ID, pictureEntityId);
        clientAPI.getProtocolHandler().sendPacket(new EntityIdChangePacket(port, pictureEntityId));
    }
}
