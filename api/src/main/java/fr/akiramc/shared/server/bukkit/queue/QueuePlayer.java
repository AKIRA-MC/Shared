package fr.akiramc.shared.server.bukkit.queue;

import java.util.UUID;

/**
 * Represents a player in a queue
 */
public interface QueuePlayer extends Comparable<QueuePlayer> {
    /**
     * Get the name of the player
     *
     * @return The name of the player
     */
    String getName();

    /**
     * Get the unique identifier of the player
     *
     * @return The unique identifier of the player
     */
    UUID getUniqueId();

    /**
     * Get the priority of the player
     *
     * @return The priority of the player
     */
    int getPriority();

    /**
     * Get the time the player was inserted in the queue in milliseconds
     *
     * @return The time the player was inserted in the queue in milliseconds
     */
    long getInserted();

    /**
     * This method is used to compare this object with the specified object for order. Returns a negative integer, zero, or a
     * positive integer as this object is less than, equal to, or greater than the specified object.
     *
     * @param other the object to be compared. This should be of the same type as the implementing class.
     * @return a negative integer, zero, or a positive integer as this object is less than, equal to, or greater than the specified object.
     */
    default int compareTo(QueuePlayer other) {
        int result = -Integer.compare(this.getPriority(), other.getPriority());

        if (result == 0) {
            if (this.getInserted() < other.getInserted()) {
                return -1;
            } else {
                return 1;
            }
        }

        return result;
    }
}
