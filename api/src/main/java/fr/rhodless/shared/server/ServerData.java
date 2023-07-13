package fr.rhodless.shared.server;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;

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
