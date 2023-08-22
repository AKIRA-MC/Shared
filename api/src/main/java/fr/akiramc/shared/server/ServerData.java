package fr.akiramc.shared.server;

public interface ServerData {
    String getId();

    String getName();

    ServerType getServerType();

    int getPort();

    int getOnlinePlayers();

    int getMaxPlayers();

    long getLastUpdate();

    long getFirstUpdate();
}
