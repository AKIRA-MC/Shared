package fr.akiramc.shared.server.bukkit.queue;

import java.util.PriorityQueue;
import java.util.UUID;

public interface ServerQueue {
    /**
     * @return The unique identifier of the queue
     */
    String getId();

    /**
     * @return The last time the queue was updated in milliseconds
     */
    long getLastUpdate();

    /**
     * @param lastUpdate The last time the queue was updated in milliseconds
     */
    void setLastUpdate(long lastUpdate);

    /**
     * @param player The unique identifier of the player to add
     */
    void addPlayer(UUID player);

    /**
     * @param player The unique identifier of the player to remove
     */
    void removePlayer(UUID player);

    /**
     * @return The list of players in the queue with their priority
     */
    PriorityQueue<QueuePlayer> getPlayers();

    /**
     * @return The next player to be removed from the queue
     */
    QueuePlayer pollPlayer();

    /**
     * @return The size of the queue
     */
    int getSize();

    /**
     * @param player The unique identifier of the player
     * @return If the player is in the queue
     */
    boolean isQueued(UUID player);

    /**
     * @param player The unique identifier of the player
     * @return The position of the player in the queue
     */
    int getPosition(UUID player);
}
