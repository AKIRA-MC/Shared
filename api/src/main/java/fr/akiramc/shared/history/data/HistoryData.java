package fr.akiramc.shared.history.data;

import fr.akiramc.shared.history.History;

import java.util.UUID;

public interface HistoryData<T extends History> {
    /**
     * @return The unique id of the history data
     */
    UUID getId();

    /**
     * @return The time of the history data
     */
    long getTime();

    /**
     * @return The history data (always extends History)
     */
    T getHistory();
}
