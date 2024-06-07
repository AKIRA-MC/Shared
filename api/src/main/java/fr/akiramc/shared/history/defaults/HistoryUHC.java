package fr.akiramc.shared.history.defaults;

import fr.akiramc.shared.history.History;

import java.util.UUID;

public interface HistoryUHC extends History {
    /**
     * @return The unique id of the host
     */
    UUID getHostUniqueId();

    /**
     * @param hostUniqueId The unique id of the host
     */
    void setHostUniqueId(UUID hostUniqueId);

    /**
     * @return The custom name of the game
     */
    String getGameName();

    /**
     * @param gameName The custom name of the game
     */
    void setGameName(String gameName);

    /**
     * @return The custom name of the game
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
