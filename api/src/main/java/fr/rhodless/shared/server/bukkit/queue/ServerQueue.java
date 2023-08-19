package fr.rhodless.shared.server.bukkit.queue;

import java.util.PriorityQueue;
import java.util.UUID;

public interface ServerQueue {

    String getId();

    long getLastUpdate();

    void setLastUpdate(long lastUpdate);

    void addPlayer(UUID player);

    void removePlayer(UUID player);

    PriorityQueue<QueuePlayer> getPlayers();

    QueuePlayer pollPlayer();

    int getSize();

    boolean isQueued(UUID player);

    int getPosition(UUID player);
}
