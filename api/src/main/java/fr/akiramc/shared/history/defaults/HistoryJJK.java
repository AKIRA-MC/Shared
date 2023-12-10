package fr.akiramc.shared.history.defaults;

import fr.akiramc.shared.history.profile.defaults.HistoryJJKProfile;
import fr.akiramc.shared.history.win.HistoryWinData;
import fr.akiramc.shared.history.win.defaults.HistoryJJKWinData;

import java.util.Collection;
import java.util.UUID;

public interface HistoryJJK extends HistoryUHC {
    Collection<HistoryJJKProfile> getProfiles();

    HistoryJJKProfile createJJKProfile(UUID uniqueId);

    HistoryJJKProfile getProfile(UUID uniqueId);

    void addProfile(HistoryJJKProfile profile);

    void removeProfile(HistoryJJKProfile profile);

    HistoryJJKWinData getWinData();
}
