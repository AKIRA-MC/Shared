package fr.akiramc.shared.server;

import fr.akiramc.shared.API;

import java.util.UUID;

public interface ServerUpdater {
    long FIRST_UPDATE = System.currentTimeMillis();
    String SERVER_ID = UUID.randomUUID().toString().substring(0, 8);

    ServerData updateServer();

    default String getServerId(int port) {
        return API.getServerHandler().getServerId(port);
    }
}
