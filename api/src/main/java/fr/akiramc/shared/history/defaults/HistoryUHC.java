package fr.akiramc.shared.history.defaults;

import fr.akiramc.shared.history.History;
import fr.akiramc.shared.history.profile.defaults.HistoryUHCProfile;
import fr.akiramc.shared.history.win.HistoryWinData;

import java.util.Collection;
import java.util.UUID;

/**
 * This interface is used to represent the history of a UHC game.
 */
public interface HistoryUHC<P extends HistoryUHCProfile, W extends HistoryWinData> extends History {
    /**
     * Returns the unique id of the host
     *
     * @return The unique id of the host
     */
    UUID getHostUniqueId();

    /**
     * Sets the unique id of the host
     *
     * @param hostUniqueId The unique id of the host
     */
    void setHostUniqueId(UUID hostUniqueId);

    /**
     * Returns the custom name of the game
     *
     * @return The custom name of the game
     */
    String getGameName();

    /**
     * Sets the custom name of the game
     *
     * @param gameName The custom name of the game
     */
    void setGameName(String gameName);

    /**
     * Returns the start time of the game
     *
     * @return The custom name of the game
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

    Collection<P> getProfiles();

    P createProfile(UUID uniqueId);

    P getProfile(UUID uniqueId);

    void addProfile(P profile);

    void removeProfile(P profile);

    W getWinData();
}
