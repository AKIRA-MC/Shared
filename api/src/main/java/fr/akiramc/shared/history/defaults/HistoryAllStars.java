package fr.akiramc.shared.history.defaults;

import fr.akiramc.shared.history.profile.defaults.HistoryAllStarsProfile;
import fr.akiramc.shared.history.win.defaults.HistoryAllStarsWinData;

import java.util.Collection;
import java.util.UUID;

/**
 * This interface is used to represent the history of a player in the AllStars game.
 */
public interface HistoryAllStars extends HistoryUHC {
    /**
     * Returns the total amount of the players profiles
     *
     * @return The total amount of the players profiles
     */
    Collection<HistoryAllStarsProfile> getProfiles();

    /**
     * Returns the created profile of the player
     *
     * @param uniqueId The unique id of the player
     * @return The profile of the player
     */
    HistoryAllStarsProfile createAllStarsProfile(UUID uniqueId);

    /**
     * Returns the profile of the player
     *
     * @param uniqueId The unique id of the player
     * @return The profile of the player
     */
    HistoryAllStarsProfile getProfile(UUID uniqueId);

    /**
     * Returns the profile of the player
     *
     * @param profile The profile to add
     */
    void addProfile(HistoryAllStarsProfile profile);

    /**
     * Removes the profile of the player
     *
     * @param profile The profile to remove
     */
    void removeProfile(HistoryAllStarsProfile profile);

    /**
     * Returns the win data of game
     *
     * @return The win data of game
     */
    HistoryAllStarsWinData getWinData();
}
