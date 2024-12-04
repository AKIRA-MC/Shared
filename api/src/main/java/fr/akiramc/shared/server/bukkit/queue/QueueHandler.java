package fr.akiramc.shared.server.bukkit.queue;

import fr.akiramc.shared.API;
import fr.akiramc.shared.mode.impl.MiniGameMode;
import fr.akiramc.shared.server.bukkit.queue.impl.GameServerQueue;
import fr.akiramc.shared.server.bukkit.queue.impl.UHCServerQueue;

import java.util.List;
import java.util.UUID;

/**
 * Represents the handler for the bukkit server queues.
 *
 * @see API#getQueueHandler()
 */
public interface QueueHandler {
    /**
     * Get the list of current queues.
     *
     * @return The list of current queues
     */
    List<ServerQueue> getQueues();

    /**
     * This method is used to remove a queue with the unique identifier of the queue
     *
     * @param id The unique identifier of the queue
     */
    void removeQueue(String id);

    /**
     * Get the list of game queues.
     *
     * @return The list of game queues
     */
    List<GameServerQueue> getGameQueues();

    /**
     * Get the list of UHC queues.
     *
     * @return The list of UHC queues
     */
    List<UHCServerQueue> getUHCQueues();

    /**
     * Get a queue with the unique identifier of the queue
     *
     * @param id The unique identifier of the queue
     * @return The queue
     */
    ServerQueue getQueue(String id);

    /**
     * Get the UHC queue of the player with the unique identifier of the player
     *
     * @param player The unique identifier of the player
     * @return The UHC queue of the player
     */
    UHCServerQueue getUHCQueue(UUID player);

    /**
     * Get the game queue of the player with the unique identifier of the player
     *
     * @param player The unique identifier of the player
     * @return The game queue of the player
     */
    GameServerQueue getGameQueue(UUID player);

    /**
     * Get if the player is in a UHC queue with the unique identifier of the player
     *
     * @param player The unique identifier of the player
     * @return If the player is in a UHC queue
     */
    boolean isInUHCQueue(UUID player);

    /**
     * Get if the player is in a game queue with the unique identifier of the player
     *
     * @param player The unique identifier of the player
     * @return If the player is in a game queue
     */
    boolean isInGameQueue(UUID player);

    /**
     * This method is used to add a player to the UHC queue with the unique identifier of the player and the unique identifier of the server
     *
     * @param player   The unique identifier of the player
     * @param serverId The unique identifier of the server
     */
    void addPlayerUHCQueue(UUID player, String serverId);

    /**
     * This method is used to add a player to the game queue with the unique identifier of the player and the game mode of the mini-game
     *
     * @param player   The unique identifier of the player
     * @param gameMode The game mode of the mini-game
     */
    void addPlayerGameQueue(UUID player, MiniGameMode gameMode);

    void addPlayerGameQueue(UUID player, String serverId);

    /**
     * Get the list of queues the player is in with the unique identifier of the player
     *
     * @param player The unique identifier of the player
     * @return The list of queues the player is in
     */
    List<ServerQueue> getQueues(UUID player);

    /**
     * This method is used to add a queue to the list of queues
     *
     * @param queue The queue to add
     */
    void addQueue(ServerQueue queue);
}
