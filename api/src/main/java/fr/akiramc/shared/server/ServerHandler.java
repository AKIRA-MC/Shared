package fr.akiramc.shared.server;

import fr.akiramc.shared.server.bukkit.BukkitServerType;
import fr.akiramc.shared.server.bukkit.impl.game.GameServerData;
import fr.akiramc.shared.server.bukkit.impl.game.MiniGameGameMode;
import fr.akiramc.shared.server.bukkit.impl.game.MiniGameGameState;
import fr.akiramc.shared.server.bukkit.impl.lobby.LobbyServerData;
import fr.akiramc.shared.server.bukkit.impl.practice.PracticeServerData;
import fr.akiramc.shared.server.bukkit.impl.uhc.UHCBlacklist;
import fr.akiramc.shared.server.bukkit.impl.uhc.UHCGameMode;
import fr.akiramc.shared.server.bukkit.impl.uhc.UHCServerData;
import fr.akiramc.shared.server.bukkit.impl.uhc.UHCStatus;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.function.BiConsumer;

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

    void removeServer(int port);

    void removeServer(ServerData serverData);

    void updateServer(ServerData serverData);

    void sendPlayer(UUID uuid, String serverId);

    String getServerId(int port);

    PracticeServerData createPracticeServerData(String id, String name, String serverId, ServerType serverType, int port, int onlinePlayers,
                                                int maxPlayers, long lastUpdate, long firstUpdate, BukkitServerType bukkitServerType);

    ServerUpdater getServerUpdater();

    void setServerUpdater(ServerUpdater serverUpdater);

    void createServer(String templateName, boolean privateServer, BiConsumer<Integer, String> portAndNameConsumer);

    LobbyServerData createLobbyServerData(String id, String name, String serverId, ServerType serverType, int port, int onlinePlayers, int maxPlayers,
                                          long lastUpdate, long firstUpdate, BukkitServerType bukkitServerType,
                                          Map<UUID, String> playersRank);

    UHCServerData createUHCServerData(String id, String name, String serverId, ServerType serverType, int port, int onlinePlayers, int maxPlayers,
                                      long lastUpdate, long firstUpdate, BukkitServerType bukkitServerType, String customName,
                                      UHCGameMode gameMode, UHCStatus status, String hostName, UUID hostUniqueId, boolean spectator,
                                      int gameDuration, int timeUntilPvP, int timeUntilBorder, int borderSize, boolean whitelisted,
                                      boolean privateServer, List<String> whitelist, List<String> scenarios, List<UUID> players,
                                      Map<UUID, UHCBlacklist> blacklists);

    GameServerData createGameServerData(String id, String name, String serverId, ServerType serverType, int port, int onlinePlayers, int maxPlayers,
                                        long lastUpdate, long firstUpdate, BukkitServerType bukkitServerType, MiniGameGameMode gameMode,
                                        MiniGameGameState gameState, String hostName, UUID hostUniqueId, List<String> whitelist);

    void deleteServer(String serverName) throws IllegalArgumentException;

    boolean isStopped();

    void setStopped(boolean stopped);

    boolean isPrivateServer(int port);

    boolean isPrivateServer(ServerData serverData);

    void removeFromPrivateServers(int port);
}
