package fr.akiramc.shared.server;

public interface ServerData {
    String getId();

    String getName();

    String getServerId();

    ServerType getServerType();

    int getPort();

    int getOnlinePlayers();

    int getMaxPlayers();

    long getLastUpdate();

    long getFirstUpdate();
}
