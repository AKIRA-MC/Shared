package fr.rhodless.shared.server.bukkit.queue;

import fr.rhodless.shared.server.bukkit.queue.impl.GameServerQueue;
import fr.rhodless.shared.server.bukkit.queue.impl.UHCServerQueue;

import java.util.List;
import java.util.UUID;

public interface QueueHandler {

    List<ServerQueue> getQueues();

    void removeQueue(String id);

    List<GameServerQueue> getGameQueues();

    List<UHCServerQueue> getUHCQueues();

    ServerQueue getQueue(String id);

    UHCServerQueue getUHCQueue(UUID player);

    GameServerQueue getGameQueue(UUID player);

    boolean isInUHCQueue(UUID player);

    boolean isInGameQueue(UUID player);

    List<ServerQueue> getQueues(UUID player);

    void addQueue(ServerQueue queue);
}
