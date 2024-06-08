package fr.akiramc.shared.history.defaults;

import fr.akiramc.shared.history.profile.defaults.HistoryWanoProfile;
import fr.akiramc.shared.history.win.defaults.HistoryWanoWinData;

import java.util.Collection;
import java.util.UUID;

/**
 * This interface is used to represent the history of a player in the Wano game.
 */
public interface HistoryWano extends HistoryUHC {
    /**
     * Returns the total amount of the players profiles
     *
     * @return The total amount of the players profiles
     */
    Collection<HistoryWanoProfile> getProfiles();

    /**
     * Returns the created profile of the player
     *
     * @param uniqueId The unique id of the player
     * @return The profile of the player
     */
    HistoryWanoProfile createWanoProfile(UUID uniqueId);

    /**
     * Returns the profile of the player
     *
     * @param uniqueId The unique id of the player
     * @return The profile of the player
     */
    HistoryWanoProfile getProfile(UUID uniqueId);

    /**
     * Add a profile to the history
     *
     * @param profile The profile to add
     */
    void addProfile(HistoryWanoProfile profile);

    /**
     * Removes the profile of the player
     *
     * @param profile The profile to remove
     */
    void removeProfile(HistoryWanoProfile profile);

    /**
     * Returns the win data of game
     *
     * @return The win data of game
     */
    HistoryWanoWinData getWinData();
}
