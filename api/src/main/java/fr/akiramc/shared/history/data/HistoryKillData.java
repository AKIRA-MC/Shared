package fr.akiramc.shared.history.data;

import java.util.UUID;

public interface HistoryKillData {
    /**
     * @return The unique id of the killer
     */
    UUID getUniqueId();

    /**
     * @return The time of the kill
     */
    long getTime();
}
