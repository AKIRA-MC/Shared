package fr.akiramc.shared.server.bukkit.queue;

import fr.akiramc.shared.server.bukkit.impl.game.MiniGameGameMode;
import fr.akiramc.shared.server.bukkit.queue.impl.GameServerQueue;
import fr.akiramc.shared.server.bukkit.queue.impl.UHCServerQueue;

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

    void addPlayerUHCQueue(UUID player, String serverId);

    void addPlayerGameQueue(UUID player, MiniGameGameMode gameMode);

    List<ServerQueue> getQueues(UUID player);

    void addQueue(ServerQueue queue);
}
