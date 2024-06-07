package fr.akiramc.shared.history.defaults;

import fr.akiramc.shared.history.profile.defaults.HistoryWanoProfile;
import fr.akiramc.shared.history.win.defaults.HistoryWanoWinData;

import java.util.Collection;
import java.util.UUID;

public interface HistoryWano extends HistoryUHC {
    /**
     * @return The total amount of the players profiles
     */
    Collection<HistoryWanoProfile> getProfiles();

    /**
     * @param uniqueId The unique id of the player
     * @return The profile of the player
     */
    HistoryWanoProfile createWanoProfile(UUID uniqueId);

    /**
     * @param uniqueId The unique id of the player
     * @return The profile of the player
     */
    HistoryWanoProfile getProfile(UUID uniqueId);

    /**
     * @param profile The profile to add
     */
    void addProfile(HistoryWanoProfile profile);

    /**
     * @param profile The profile to remove
     */
    void removeProfile(HistoryWanoProfile profile);

    /**
     * @return The win data of game
     */
    HistoryWanoWinData getWinData();
}
