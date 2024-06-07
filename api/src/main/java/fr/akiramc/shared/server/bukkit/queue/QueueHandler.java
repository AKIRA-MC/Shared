package fr.akiramc.shared.server.bukkit.queue;

import fr.akiramc.shared.API;
import fr.akiramc.shared.server.bukkit.impl.game.MiniGameGameMode;
import fr.akiramc.shared.server.bukkit.queue.impl.GameServerQueue;
import fr.akiramc.shared.server.bukkit.queue.impl.UHCServerQueue;

import java.util.List;
import java.util.UUID;

/**
 * @see API#getQueueHandler()
 */
public interface QueueHandler {
    /**
     * @return The list of current queues
     */
    List<ServerQueue> getQueues();

    /**
     * @param id The unique identifier of the queue
     */
    void removeQueue(String id);

    /**
     * @return The list of game queues
     */
    List<GameServerQueue> getGameQueues();

    /**
     * @return The list of UHC queues
     */
    List<UHCServerQueue> getUHCQueues();

    /**
     * @param id The unique identifier of the queue
     * @return The queue
     */
    ServerQueue getQueue(String id);

    /**
     * @param player The unique identifier of the player
     * @return The UHC queue of the player
     */
    UHCServerQueue getUHCQueue(UUID player);

    /**
     * @param player The unique identifier of the player
     * @return The game queue of the player
     */
    GameServerQueue getGameQueue(UUID player);

    /**
     * @param player The unique identifier of the player
     * @return If the player is in a UHC queue
     */
    boolean isInUHCQueue(UUID player);

    /**
     * @param player The unique identifier of the player
     * @return If the player is in a game queue
     */
    boolean isInGameQueue(UUID player);

    /**
     * @param player   The unique identifier of the player
     * @param serverId The unique identifier of the server
     */
    void addPlayerUHCQueue(UUID player, String serverId);

    /**
     * @param player   The unique identifier of the player
     * @param gameMode The game mode of the mini-game
     */
    void addPlayerGameQueue(UUID player, MiniGameGameMode gameMode);

    /**
     * @param player The unique identifier of the player
     * @return The list of queues the player is in
     */
    List<ServerQueue> getQueues(UUID player);

    /**
     * @param queue The queue to add
     */
    void addQueue(ServerQueue queue);
}
