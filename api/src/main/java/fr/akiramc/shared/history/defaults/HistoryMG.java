package fr.akiramc.shared.history.defaults;

import fr.akiramc.shared.history.History;

/**
 * This interface is used to represent the history of a player in a minigame.
 */
public interface HistoryMG extends History {
    /**
     * Returns the host unique id
     *
     * @return The host unique id
     */
    long getStartTime();

    /**
     * Sets the start time of the game
     *
     * @param startTime The start time of the game
     */
    void setStartTime(long startTime);

    /**
     * Returns the end time of the game
     *
     * @return The end time of the game
     */
    long getEndTime();

    /**
     * Sets the end time of the game
     *
     * @param endTime The end time of the game
     */
    void setEndTime(long endTime);

    /**
     * Returns the duration of the game
     *
     * @return The duration of the game
     */
    long getDuration();
}
