package fr.akiramc.shared.server;

public interface ServerData {
    /**
     * @return The server id
     */
    String getId();

    /**
     * @return The server name
     */
    String getName();

    /**
     * @return The server string id
     */
    String getServerId();

    /**
     * @return The server type
     */
    ServerType getServerType();

    /**
     * @return The port of the server
     */
    int getPort();

    /**
     * @return The online players on the server
     */
    int getOnlinePlayers();

    /**
     * @return The max players on the server
     */
    int getMaxPlayers();

    /**
     * @return The last time the server was updated in milliseconds
     */
    long getLastUpdate();

    /**
     * @return The first time the server was updated in milliseconds
     */
    long getFirstUpdate();
}
