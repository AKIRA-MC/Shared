package fr.akiramc.shared.server.bukkit.queue;

import java.util.UUID;

public interface QueuePlayer extends Comparable<QueuePlayer> {

    String getName();

    UUID getUniqueId();

    int getPriority();

    long getInserted();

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
