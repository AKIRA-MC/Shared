package fr.akiramc.shared.server;

import fr.akiramc.shared.API;
import fr.akiramc.shared.mode.impl.MiniGameMode;
import fr.akiramc.shared.mode.impl.UHCMode;
import fr.akiramc.shared.server.bukkit.BukkitServerType;
import fr.akiramc.shared.server.bukkit.impl.mode.ModeStatus;
import fr.akiramc.shared.server.bukkit.impl.mode.game.GameServerData;
import fr.akiramc.shared.server.bukkit.impl.lobby.LobbyServerData;
import fr.akiramc.shared.server.bukkit.impl.practice.PracticeServerData;
import fr.akiramc.shared.server.bukkit.impl.mode.uhc.UHCBlacklist;
import fr.akiramc.shared.server.bukkit.impl.mode.uhc.UHCServerData;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.function.BiConsumer;

/**
 * This interface is used to manage the servers
 *
 * @see API#getServerHandler()
 */
public interface ServerHandler {
    /**
     * Returns the list of the online servers
     * The list is not modifiable, use {@link #addServer(ServerData)} and {@link #removeServer(ServerData)}
     * or {@link #updateServer(ServerData)} to modify the list
     *
     * @return The list of servers
     */
    Collection<ServerData> getServers();

    /**
     * Returns the list of the online servers of the specified type
     * The list is not modifiable, use {@link #addServer(ServerData)} and {@link #removeServer(ServerData)}
     * or {@link #updateServer(ServerData)} to modify the list
     *
     * @param serverType The type of the server
     * @return The list of the online servers of the specified type
     */
    Collection<ServerData> getServers(ServerType serverType);

    /**
     * Returns the list of the online servers of the specified type
     * The map is directly modifiable, it should not be used
     * normally, use with caution
     * <p>
     * The value is fully updated twice a second (the map gets cleared and re-populated)
     *
     * @return The list of the online players and their server
     */
    Map<UUID, String> getNetworkPlayers();

    /**
     * Returns the server in which the player is connected
     * <p>
     * The value cannot be null unless if the player is not online
     *
     * @param uuid The unique identifier of the player
     * @return The server in which the player is connected
     */
    String getServerForPlayer(UUID uuid);

    /**
     * This method will always work, even if the player never logged in
     *
     * @param uuid The unique identifier of the player
     * @return If the player is online
     */
    boolean isPlayerOnline(UUID uuid);

    /**
     * Returns the server with the specified unique identifier
     *
     * @param id The unique identifier of the server
     * @return The server
     */
    ServerData getServer(String id);

    /**
     * Returns the server with the specified port, if the server does not
     * exist, it will return null
     *
     * @param port The port of the server
     * @return The server data
     */
    ServerData getServer(int port);

    /**
     * This method is not supposed to be used if a server
     * already exists with the same unique identifier
     *
     * @param serverData The server to add
     */
    void addServer(ServerData serverData);

    /**
     * This method remove the server with the specified unique identifier
     *
     * @param id The unique identifier of the server to remove
     */
    void removeServer(String id);

    /**
     * This method remove the server with the specified port
     *
     * @param port The port of the server to remove
     */
    void removeServer(int port);

    /**
     * This method remove the server with the specified server data
     *
     * @param serverData The server to remove
     */
    void removeServer(ServerData serverData);

    /**
     * If the server does not exist, it will be created
     *
     * @param serverData The server to update
     */
    void updateServer(ServerData serverData);

    /**
     * This method will send the player to the specified server
     * If the server does not exist, the method will do nothing
     *
     * @param uuid     The unique identifier of the player
     * @param serverId The server to send the player to
     */
    void sendPlayer(UUID uuid, String serverId);

    /**
     * This method may return null if the server does not exist
     *
     * @param port The port of the server
     * @return The unique identifier of the server
     */
    String getServerId(int port);

    /**
     * This method is used to create a new practice server data object
     *
     * @param id               The unique identifier of the server
     * @param name             The name of the server
     * @param serverId         The server string id
     * @param serverType       The type of the server
     * @param port             The port of the server
     * @param onlinePlayers    The online players on the server
     * @param maxPlayers       The max players on the server
     * @param lastUpdate       The last time the server was updated in milliseconds
     * @param firstUpdate      The first time the server was updated in milliseconds
     * @param bukkitServerType The type of the server
     * @return The practice server data
     */
    PracticeServerData createPracticeServerData(String id, String name, String serverId, ServerType serverType, int port, int onlinePlayers,
                                                int maxPlayers, long lastUpdate, long firstUpdate, BukkitServerType bukkitServerType);

    /**
     * The server updater can be null if the server does not handle it
     *
     * @return The current server updater
     * @see #setServerUpdater(ServerUpdater) to set the server updater
     */
    ServerUpdater getServerUpdater();

    /**
     * This method will override any existing server updater
     *
     * @param serverUpdater The server updater
     */
    void setServerUpdater(ServerUpdater serverUpdater);

    String getServerOption(String name);

    String getServerOption(String name, String defaultOption);

    /**
     * This method will create a new server with the specified template
     *
     * @param templateName        The name of the template
     * @param privateServer       If the server is private
     * @param mumble              If the server has mumble
     * @param vanillaForests      If the server has vanilla forests
     * @param portAndNameConsumer The port and the name of the server
     */
    void createServer(String templateName, Map<String, String> options,
                      BiConsumer<Integer, String> portAndNameConsumer);

    void createServer(String templateName,
                      BiConsumer<Integer, String> portAndNameConsumer);

    void createServer(String templateName, UUID creator,
                      BiConsumer<Integer, String> portAndNameConsumer);


    /**
     * This method will create a new server with the specified template
     *
     * @param templateName        The name of the template
     * @param creator             The unique identifier of the creator
     * @param privateServer       If the server is private
     * @param mumble              If the server has mumble
     * @param vanillaForests      If the server has vanilla forests
     * @param portAndNameConsumer The port and the name of the server
     */
    void createServer(String templateName, UUID creator, Map<String, String> options,
                      BiConsumer<Integer, String> portAndNameConsumer);

    /**
     * This method is used to create a new lobby server data object
     *
     * @param id               The unique identifier of the server
     * @param name             The name of the server
     * @param serverId         The server string id
     * @param serverType       The type of the server
     * @param port             The port of the server
     * @param onlinePlayers    The online players on the server
     * @param maxPlayers       The max players on the server
     * @param lastUpdate       The last time the server was updated in milliseconds
     * @param firstUpdate      The first time the server was updated in milliseconds
     * @param bukkitServerType The type of the server
     * @param playersRank      The players and their rank
     * @return The lobby server data
     */
    LobbyServerData createLobbyServerData(String id, String name, String serverId, ServerType serverType, int port, int onlinePlayers, int maxPlayers,
                                          long lastUpdate, long firstUpdate, BukkitServerType bukkitServerType,
                                          Map<UUID, String> playersRank);

    /**
     * This method is used to create a new uhc server data object
     *
     * @param id               The unique identifier of the server
     * @param name             The name of the server
     * @param serverId         The server string id
     * @param serverType       The type of the server
     * @param port             The port of the server
     * @param onlinePlayers    The online players on the server
     * @param maxPlayers       The max players on the server
     * @param lastUpdate       The last time the server was updated in milliseconds
     * @param firstUpdate      The first time the server was updated in milliseconds
     * @param bukkitServerType The type of the server
     * @param customName       The custom name of the server
     * @param gameMode         The game mode of the server
     * @param status           The status of the server
     * @param hostName         The name of the host
     * @param hostUniqueId     The unique identifier of the host
     * @param spectator        If the player is a spectator
     * @param gameDuration     The duration of the game
     * @param timeUntilPvP     The time until PvP
     * @param timeUntilBorder  The time until the border
     * @param borderSize       The size of the border
     * @param whitelisted      If the server is whitelisted
     * @param privateServer    If the server is private
     * @param whitelist        The list of whitelisted players
     * @param scenarios        The list of scenarios
     * @param players          The list of players
     * @param blacklists       The list of blacklists
     * @return The UHC server data
     */
    UHCServerData createUHCServerData(String id, String name, String serverId, ServerType serverType, int port, int onlinePlayers, int maxPlayers,
                                      long lastUpdate, long firstUpdate, BukkitServerType bukkitServerType, String customName,
                                      UHCMode gameMode, ModeStatus status, String hostName, UUID hostUniqueId, boolean spectator,
                                      int gameDuration, int timeUntilPvP, int timeUntilBorder, int borderSize, boolean whitelisted,
                                      boolean privateServer, List<String> whitelist, List<String> scenarios, List<UUID> players,
                                      Map<UUID, UHCBlacklist> blacklists);

    /**
     * This method is used to create a new game server data object
     *
     * @param id               The unique identifier of the server
     * @param name             The name of the server
     * @param serverId         The server string id
     * @param serverType       The type of the server
     * @param port             The port of the server
     * @param onlinePlayers    The online players on the server
     * @param maxPlayers       The max players on the server
     * @param lastUpdate       The last time the server was updated in milliseconds
     * @param firstUpdate      The first time the server was updated in milliseconds
     * @param bukkitServerType The type of the server
     * @param gameMode         The game mode of the mini-game
     * @param status        The game state of the mini-game
     * @return The game server data
     */
    GameServerData createGameServerData(String id, String name, String serverId, ServerType serverType, int port, int onlinePlayers, int maxPlayers,
                                        long lastUpdate, long firstUpdate, BukkitServerType bukkitServerType,
                                        MiniGameMode gameMode, ModeStatus status, String hostName, UUID hostUniqueId, boolean privateServer, List<UUID> players, List<String> whitelist, boolean whitelisted);

    /**
     * This method is used to delete the server with the specified name
     *
     * @param serverName The name of the server
     * @throws IllegalArgumentException If the server handler isn't supported on this instance (e.g. Discord Bot)
     */
    void deleteServer(String serverName) throws IllegalArgumentException;

    /**
     * Get if the current server is stopped
     *
     * @return If the current server is stopped
     */
    boolean isStopped();

    /**
     * Set if the current server is stopped
     *
     * @param stopped If the current server is stopped
     */
    void setStopped(boolean stopped);

    /**
     * Get the unique identifier of the creator
     *
     * @return The unique identifier of the creator or null if the creator is not set
     */
    UUID getCreator();
}
