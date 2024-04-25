package fr.akiramc.shared.history.defaults;

import fr.akiramc.shared.history.profile.defaults.HistoryAllStarsProfile;
import fr.akiramc.shared.history.win.defaults.HistoryAllStarsWinData;

import java.util.Collection;
import java.util.UUID;

public interface HistoryAllStars extends HistoryUHC {
    Collection<HistoryAllStarsProfile> getProfiles();

    HistoryAllStarsProfile createAllStarsProfile(UUID uniqueId);

    HistoryAllStarsProfile getProfile(UUID uniqueId);

    void addProfile(HistoryAllStarsProfile profile);

    void removeProfile(HistoryAllStarsProfile profile);

    HistoryAllStarsWinData getWinData();
}
