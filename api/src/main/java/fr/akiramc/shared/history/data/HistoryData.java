package fr.akiramc.shared.history.data;

import fr.akiramc.shared.history.History;

import java.util.UUID;

/**
 * This interface is used to represent the data of a history.
 *
 * @param <T> The history type
 */
public interface HistoryData<T extends History> {
    /**
     * Returns the unique id of the history data
     *
     * @return The unique id of the history data
     */
    UUID getId();

    /**
     * Returns the time of the history data
     *
     * @return The time of the history data
     */
    long getTime();

    /**
     * Returns the history data (always extends History)
     *
     * @return The history data (always extends History)
     */
    T getHistory();
}
