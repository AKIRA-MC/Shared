package fr.akiramc.shared.server;

import fr.akiramc.shared.API;

import java.util.UUID;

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
     * @param port The port of the server
     * @return The server id
     */
    default String getServerId(int port) {
        return API.getServerHandler().getServerId(port);
    }
}
