package fr.akiramc.shared.server;

import com.google.common.collect.Sets;
import com.hazelcast.map.IMap;
import eu.cloudnetservice.driver.inject.InjectionLayer;
import eu.cloudnetservice.driver.provider.CloudServiceProvider;
import eu.cloudnetservice.driver.provider.ServiceTaskProvider;
import eu.cloudnetservice.driver.provider.SpecificCloudServiceProvider;
import eu.cloudnetservice.driver.service.ServiceConfiguration;
import eu.cloudnetservice.driver.service.ServiceInfoSnapshot;
import eu.cloudnetservice.driver.service.ServiceTask;
import fr.akiramc.shared.ClientAPI;
import fr.akiramc.shared.mode.impl.MiniGameMode;
import fr.akiramc.shared.mode.impl.uhc.UHCMode;
import fr.akiramc.shared.protocol.ProtocolHandler;
import fr.akiramc.shared.server.bukkit.BukkitServerType;
import fr.akiramc.shared.server.bukkit.impl.game.ClientGameServerData;
import fr.akiramc.shared.server.bukkit.impl.mode.ModeStatus;
import fr.akiramc.shared.server.bukkit.impl.mode.game.GameServerData;
import fr.akiramc.shared.server.bukkit.impl.lobby.ClientLobbyServerData;
import fr.akiramc.shared.server.bukkit.impl.lobby.LobbyServerData;
import fr.akiramc.shared.server.bukkit.impl.mode.uhc.UHCBlacklist;
import fr.akiramc.shared.server.bukkit.impl.mode.uhc.UHCServerData;
import fr.akiramc.shared.server.bukkit.impl.practice.ClientPracticeServerData;
import fr.akiramc.shared.server.bukkit.impl.practice.PracticeServerData;
import fr.akiramc.shared.server.bukkit.impl.uhc.*;
import fr.akiramc.shared.server.protocol.entityid.EntityIdChangePacket;
import fr.akiramc.shared.server.protocol.send.SendPlayerPacket;
import fr.akiramc.shared.server.protocol.update.packet.ServerCreatePacket;
import fr.akiramc.shared.server.protocol.update.packet.ServerDeletePacket;
import fr.akiramc.shared.server.protocol.update.listener.ServerListener;
import fr.akiramc.shared.server.protocol.update.packet.ServerUpdatePacket;
import lombok.Getter;
import lombok.Setter;
import org.apache.commons.lang3.function.TriConsumer;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Getter
@Setter
public class ClientServerHandler implements ServerHandler {
    private static final String JVM_OPTION_BASE = "-Dfr.akiramc.shared.";
    public static final String PICTURES_ENTITY_ID = "pictures";

    private final Map<String, ClientServerData> serversData = new ConcurrentHashMap<>();
    private final Map<UUID, String> networkPlayers = new ConcurrentHashMap<>();

    private final IMap<String, Integer> customData;

    private int currentPictureEntityId;

    private String ip;
    private int port;
    private UUID creator;

    private final ServerUpdaterThread thread;
    private final ClientAPI clientAPI;
    private ServerUpdater serverUpdater;
    private boolean cloudNet;
    private boolean stopped;
    private ServerData currentFirstServerData = null;

    public ClientServerHandler(String ip, int port, ClientAPI clientAPI) {
        this.ip = ip;
        this.port = port;
        this.clientAPI = clientAPI;
        this.thread = new ServerUpdaterThread(this);

        String creator = this.getServerOption("creator", "00000000-0000-0000-0000-000000000000");
        UUID fromProperties = UUID.fromString(creator);
        this.creator = fromProperties.getMostSignificantBits() == 0 && fromProperties.getLeastSignificantBits() == 0 ? null : fromProperties;

        this.customData = clientAPI.getHazelcastHandler().getMap("customData");

        this.currentPictureEntityId = customData.getOrDefault(PICTURES_ENTITY_ID, 1_000);

        ProtocolHandler protocolHandler = clientAPI.getProtocolHandler();
        ServerListener serverListener = new ServerListener(clientAPI, this);
        protocolHandler.registerAdapter(ServerCreatePacket.class, serverListener);
        protocolHandler.registerAdapter(ServerDeletePacket.class, serverListener);
        protocolHandler.registerAdapter(ServerUpdatePacket.class, serverListener);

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
    public void createServer(String templateName, Map<String, String> options, TriConsumer<String, Integer, String> portAndNameConsumer) {
        this.createServer(templateName, new UUID(0, 0), options, portAndNameConsumer);
    }

    @Override
    public void createServer(String templateName, UUID creator, TriConsumer<String, Integer, String> portAndNameConsumer) {
        this.createServer(templateName, creator, new HashMap<>(), portAndNameConsumer);
    }

    @Override
    public void createServer(String templateName, TriConsumer<String, Integer, String> portAndNameConsumer) {
        this.createServer(templateName, new UUID(0, 0), new HashMap<>(), portAndNameConsumer);
    }

    @Override
    public void createServer(String templateName, UUID creator, Map<String, String> options,
                             TriConsumer<String, Integer, String> portAndNameConsumer) {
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
            SpecificCloudServiceProvider provider = serviceInfo.provider();
            provider.addJvmOptions(
                    JVM_OPTION_BASE + "creator=" + (creator == null ? new UUID(0, 0) : creator));

            for (Map.Entry<String, String> option : options.entrySet()) {
                String key = option.getKey();
                String value = option.getValue();
                provider.addJvmOptions(JVM_OPTION_BASE + key.toLowerCase() + "=" + value);
            }

            provider.startAsync();
            int port = serviceInfo.address().port();
            String serverName = serviceInfo.name();
            String ip = serviceInfo.address().host();

            portAndNameConsumer.accept(ip, port, serverName);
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
    public LobbyServerData createLobbyServerData(String id, String name, String serverId, ServerType serverType, int port, int onlinePlayers,
                                                 int maxPlayers, long lastUpdate, long firstUpdate, BukkitServerType bukkitServerType,
                                                 Map<UUID, String> playersRank) {
        UUID creator = this.creator == null ? new UUID(0, 0) : this.creator;
        return new ClientLobbyServerData(id, creator, name, serverId, serverType, ip, port, onlinePlayers, maxPlayers, lastUpdate, firstUpdate,
                bukkitServerType, playersRank);
    }

    @Override
    public UHCServerData createUHCServerData(String id, String name, String serverId, ServerType serverType, int port, int onlinePlayers, int maxPlayers,
                                             long lastUpdate, long firstUpdate, BukkitServerType bukkitServerType, String customName,
                                             UHCMode gameMode, ModeStatus status, String hostName, UUID hostUniqueId, boolean spectator,
                                             int gameDuration, int timeUntilPvP, int timeUntilBorder, int borderSize, boolean whitelisted,
                                             boolean privateServer, List<String> whitelist, List<String> scenarios, List<UUID> players,
                                             Map<UUID, UHCBlacklist> blacklists) {
        Map<UUID, ClientUHCBlacklist> blacklistsMap = new HashMap<>();
        blacklists.forEach((uuid, uhcBlacklist) -> blacklistsMap.put(uuid, (ClientUHCBlacklist) uhcBlacklist));

        UUID creator = this.creator == null ? new UUID(0, 0) : this.creator;
        return new ClientUHCServerData(id, creator, name, serverId, serverType, ip, port, onlinePlayers, maxPlayers, lastUpdate, firstUpdate, bukkitServerType,
                customName, gameMode, status, hostName, hostUniqueId, spectator, gameDuration, timeUntilPvP, timeUntilBorder, borderSize,
                whitelisted, privateServer, whitelist, scenarios, players, blacklistsMap);
    }

    @Override
    public GameServerData createGameServerData(String id, String name, String serverId, ServerType serverType, int port, int onlinePlayers, int maxPlayers,
                                               long lastUpdate, long firstUpdate, BukkitServerType bukkitServerType,
                                               MiniGameMode gameMode, ModeStatus status, String hostName, UUID hostUniqueId, boolean privateServer, List<UUID> players, List<String> whitelist, boolean whitelisted) {
        UUID creator = this.creator == null ? new UUID(0, 0) : this.creator;
        return new ClientGameServerData(id, creator, name, serverId, serverType, ip, port, onlinePlayers, maxPlayers, lastUpdate, firstUpdate, bukkitServerType,
                gameMode, status, hostName, hostUniqueId, whitelisted, privateServer, whitelist, players);
    }

    @Override
    public PracticeServerData createPracticeServerData(String id, String name, String serverId, ServerType serverType, int port, int onlinePlayers,
                                                       int maxPlayers, long lastUpdate, long firstUpdate,
                                                       BukkitServerType bukkitServerType) {
        UUID creator = this.creator == null ? new UUID(0, 0) : this.creator;
        return new ClientPracticeServerData(id, creator, name, serverId, serverType, ip, port, onlinePlayers, maxPlayers, lastUpdate,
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
    public String getServerOption(String name) {
        return System.getProperty(JVM_OPTION_BASE.replace("-D", "")  + name.toLowerCase());
    }

    @Override
    public String getServerOption(String name, String defaultOption) {
        return System.getProperty(JVM_OPTION_BASE.replace("-D", "") + name.toLowerCase(), defaultOption);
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
        ClientServerData clientServerData = this.serversData.remove(id);

        if (clientServerData == null) {
            return;
        }
        clientAPI.getProtocolHandler().sendPacket(new ServerDeletePacket(clientServerData));
    }

    @Override
    public void removeServer(String ip, int port) {
        for (ClientServerData value : this.serversData.values()) {
            if (value.getPort() == port && value.getIp().equals(ip)) {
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
    public ServerData getServer(String ip, int port) {
        for (ServerData server : serversData.values()) {
            if (server.getPort() == port && server.getIp().equals(ip)) {
                return server;
            }
        }

        return null;
    }

    @Override
    public String getServerId(String ip, int port) {
        if (!cloudNet) {
            throw new UnsupportedOperationException("CloudNet module not found, cannot get server id.");
        }

        for (ServiceInfoSnapshot runningService : InjectionLayer.ext().instance(CloudServiceProvider.class).runningServices()) {
            if (runningService.address().port() == port && runningService.address().host().equals(ip)) {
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
