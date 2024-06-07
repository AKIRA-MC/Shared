package fr.akiramc.shared.server.bukkit.queue;

import java.util.UUID;

public interface QueuePlayer extends Comparable<QueuePlayer> {
    /**
     * @return The name of the player
     */
    String getName();

    /**
     * @return The unique identifier of the player
     */
    UUID getUniqueId();

    /**
     * @return The priority of the player
     */
    int getPriority();

    /**
     * @return The time the player was inserted in the queue in milliseconds
     */
    long getInserted();

    /**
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
