package fr.akiramc.shared.history.defaults;

import fr.akiramc.shared.history.History;

public interface HistoryMG extends History {
    /**
     * @return The host unique id
     */
    long getStartTime();

    /**
     * @param startTime The start time of the game
     */
    void setStartTime(long startTime);

    /**
     * @return The end time of the game
     */
    long getEndTime();

    /**
     * @param endTime The end time of the game
     */
    void setEndTime(long endTime);

    /**
     * @return The duration of the game
     */
    long getDuration();
}
