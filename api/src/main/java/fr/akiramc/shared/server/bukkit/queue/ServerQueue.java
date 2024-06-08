package fr.akiramc.shared.server.bukkit.queue;

import java.util.PriorityQueue;
import java.util.UUID;

/**
 * Represents a queue for a server
 */
public interface ServerQueue {
    /**
     * Get the unique identifier of the queue
     *
     * @return The unique identifier of the queue
     */
    String getId();

    /**
     * Get the last time the queue was updated in milliseconds
     *
     * @return The last time the queue was updated in milliseconds
     */
    long getLastUpdate();

    /**
     * Set the last time the queue was updated in milliseconds
     *
     * @param lastUpdate The last time the queue was updated in milliseconds
     */
    void setLastUpdate(long lastUpdate);

    /**
     * This method is used to add a player to the queue with the unique identifier of the player
     *
     * @param player The unique identifier of the player to add
     */
    void addPlayer(UUID player);

    /**
     * This method is used to remove a player from the queue with the unique identifier of the player
     *
     * @param player The unique identifier of the player to remove
     */
    void removePlayer(UUID player);

    /**
     * Get the list of players in the queue with their priority
     *
     * @return The list of players in the queue with their priority
     */
    PriorityQueue<QueuePlayer> getPlayers();

    /**
     * This method is used to get the next player to be removed from the queue
     *
     * @return The next player to be removed from the queue
     */
    QueuePlayer pollPlayer();

    /**
     * Get th size of the queue to know how many players are in the queue
     *
     * @return The size of the queue
     */
    int getSize();

    /**
     * Get if the player is in the queue with the unique identifier of the player
     *
     * @param player The unique identifier of the player
     * @return If the player is in the queue
     */
    boolean isQueued(UUID player);

    /**
     * Get the position of the player in the queue with the unique identifier of the player
     *
     * @param player The unique identifier of the player
     * @return The position of the player in the queue
     */
    int getPosition(UUID player);
}
