package fr.akiramc.shared.server;

import fr.akiramc.shared.API;

public interface ServerUpdater {
    long FIRST_UPDATE = System.currentTimeMillis();

    ServerData updateServer();

    default String getServerId(int port) {
        return API.getServerHandler().getServerId(port);
    }
}
