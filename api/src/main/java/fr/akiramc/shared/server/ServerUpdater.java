package fr.akiramc.shared.server;

import fr.akiramc.shared.API;

import java.util.UUID;

/**
 * This interface is used to update the server data. The returned value will be used across
 * the network to display the server data.
 */
public interface ServerUpdater {
    long FIRST_UPDATE = System.currentTimeMillis();
    String SERVER_ID = UUID.randomUUID().toString().substring(0, 8);

    /**
     * This method is used to update the server data. The returned value will be used across
     * the network to display the server data.
     *
     * @return The updated server data
     */
    ServerData updateServer();

    /**
     * Get the server id of the server with the given port
     *
     * @param port The port of the server
     * @return The server id
     */
    default String getServerId(String ip, int port) {
        ServerHandler serverHandler = API.getServerHandler();
        if (serverHandler.getCurrentFirstServerData() == null || serverHandler.getCurrentFirstServerData().getId() == null) {
            return API.getServerHandler().getServerId(ip, port);
        }

        return serverHandler.getCurrentFirstServerData().getId();
    }
}
