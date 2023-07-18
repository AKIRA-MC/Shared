package fr.rhodless.shared.server;

import fr.rhodless.shared.server.bukkit.BukkitServerType;
import fr.rhodless.shared.server.bukkit.lobby.LobbyServerData;

import java.util.Collection;
import java.util.Map;
import java.util.UUID;

public interface ServerHandler {
    Collection<ServerData> getServers();

    Collection<ServerData> getServers(ServerType serverType);

    Map<UUID, String> getNetworkPlayers();

    String getServerForPlayer(UUID uuid);

    boolean isPlayerOnline(UUID uuid);

    ServerData getServer(String id);

    ServerData getServer(int port);

    void addServer(ServerData serverData);

    void removeServer(String id);

    void removeServer(ServerData serverData);

    void updateServer(ServerData serverData);

    void sendPlayer(UUID uuid, String serverId);

    String getServerId(int port);

    ServerUpdater getServerUpdater();

    void setServerUpdater(ServerUpdater serverUpdater);

    LobbyServerData createLobbyServerData(String id, String name, ServerType serverType, int port, int onlinePlayers, int maxPlayers, long lastUpdate, long firstUpdate, BukkitServerType bukkitServerType, Map<UUID, String> playersRank);
}
