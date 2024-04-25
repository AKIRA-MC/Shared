package fr.akiramc.shared.history.defaults;

import fr.akiramc.shared.history.profile.defaults.HistoryWanoProfile;
import fr.akiramc.shared.history.win.defaults.HistoryWanoWinData;

import java.util.Collection;
import java.util.UUID;

public interface HistoryWano extends HistoryUHC {
    Collection<HistoryWanoProfile> getProfiles();

    HistoryWanoProfile createWanoProfile(UUID uniqueId);

    HistoryWanoProfile getProfile(UUID uniqueId);

    void addProfile(HistoryWanoProfile profile);

    void removeProfile(HistoryWanoProfile profile);

    HistoryWanoWinData getWinData();
}
