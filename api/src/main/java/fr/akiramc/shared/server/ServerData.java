package fr.akiramc.shared.server;

import java.util.UUID;

/**
 * This interface is used to get the server data. The returned value will be used across
 * the network to display the server data.
 */
public interface ServerData {
    /**
     * Get the server id of the server
     *
     * @return The server id
     */
    String getId();

    /**
     * Get the creator of the server
     *
     * @return The creator of the server
     */
    UUID getCreator();

    /**
     * Get the server name
     *
     * @return The server name
     */
    String getName();

    /**
     * Get the unique server id
     *
     * @return The server string id
     */
    String getServerId();

    /**
     * Get the server type of the server (Proxy or Bukkit)
     *
     * @return The server type
     */
    ServerType getServerType();

    /**
     * Get the ip of the server
     *
     * @return The ip of the server
     */
    String getIp();

    /**
     * Get the port of the server
     *
     * @return The port of the server
     */
    int getPort();

    /**
     * Get the online players on the server
     *
     * @return The online players on the server
     */
    int getOnlinePlayers();

    /**
     * Get the max players on the server
     *
     * @return The max players on the server
     */
    int getMaxPlayers();

    /**
     * Get the last time the server was updated in milliseconds
     *
     * @return The last time the server was updated in milliseconds
     */
    long getLastUpdate();

    /**
     * Get the first time the server was updated in milliseconds
     *
     * @return The first time the server was updated in milliseconds
     */
    long getFirstUpdate();
}
