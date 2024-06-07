package fr.akiramc.shared.history.defaults;

import fr.akiramc.shared.history.profile.defaults.HistoryJJKProfile;
import fr.akiramc.shared.history.win.defaults.HistoryJJKWinData;

import java.util.Collection;
import java.util.UUID;

public interface HistoryJJK extends HistoryUHC {
    /**
     * @return The total amount of the players profiles
     */
    Collection<HistoryJJKProfile> getProfiles();

    /**
     * @param uniqueId The unique id of the player
     * @return The profile of the player
     */
    HistoryJJKProfile createJJKProfile(UUID uniqueId);

    /**
     * @param uniqueId The unique id of the player
     * @return The profile of the player
     */
    HistoryJJKProfile getProfile(UUID uniqueId);

    /**
     * @param profile The profile to add
     */
    void addProfile(HistoryJJKProfile profile);

    /**
     * @param profile The profile to remove
     */
    void removeProfile(HistoryJJKProfile profile);

    /**
     * @return The win data of game
     */
    HistoryJJKWinData getWinData();
}
