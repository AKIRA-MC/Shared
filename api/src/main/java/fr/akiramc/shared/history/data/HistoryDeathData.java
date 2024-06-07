package fr.akiramc.shared.history.data;

import java.util.UUID;

public interface HistoryDeathData {
    /**
     * @return The unique id of the dead player
     */
    UUID getUniqueId();

    /**
     * @return The time of the death
     */
    long getTime();
}
