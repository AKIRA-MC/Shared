package fr.akiramc.shared.history.defaults;

import fr.akiramc.shared.history.profile.defaults.HistoryJJKProfile;
import fr.akiramc.shared.history.win.defaults.HistoryJJKWinData;

import java.util.Collection;
import java.util.UUID;

/**
 * This interface is used to represent the history of a player in the JJK game.
 */
public interface HistoryJJK extends HistoryUHC {
    /**
     * Returns the total amount of the players profiles
     *
     * @return The total amount of the players profiles
     */
    Collection<HistoryJJKProfile> getProfiles();

    /**
     * Returns the created profile of the player
     *
     * @param uniqueId The unique id of the player
     * @return The profile of the player
     */
    HistoryJJKProfile createJJKProfile(UUID uniqueId);

    /**
     * Returns the profile of the player
     *
     * @param uniqueId The unique id of the player
     * @return The profile of the player
     */
    HistoryJJKProfile getProfile(UUID uniqueId);

    /**
     * Returns the profile of the player
     *
     * @param profile The profile to add
     */
    void addProfile(HistoryJJKProfile profile);

    /**
     * Removes the profile of the player
     *
     * @param profile The profile to remove
     */
    void removeProfile(HistoryJJKProfile profile);

    /**
     * Returns the win data of game
     *
     * @return The win data of game
     */
    HistoryJJKWinData getWinData();
}
