package fr.akiramc.shared.history.defaults;

import fr.akiramc.shared.history.profile.defaults.HistoryAllStarsProfile;
import fr.akiramc.shared.history.win.defaults.HistoryAllStarsWinData;

import java.util.Collection;
import java.util.UUID;

public interface HistoryAllStars extends HistoryUHC {
    /**
     * @return The total amount of the players profiles
     */
    Collection<HistoryAllStarsProfile> getProfiles();

    /**
     * @param uniqueId The unique id of the player
     * @return The profile of the player
     */
    HistoryAllStarsProfile createAllStarsProfile(UUID uniqueId);

    /**
     * @param uniqueId The unique id of the player
     * @return The profile of the player
     */
    HistoryAllStarsProfile getProfile(UUID uniqueId);

    /**
     * @param profile The profile to add
     */
    void addProfile(HistoryAllStarsProfile profile);

    /**
     * @param profile The profile to remove
     */
    void removeProfile(HistoryAllStarsProfile profile);

    /**
     * @return The win data of game
     */
    HistoryAllStarsWinData getWinData();
}
