package fr.akiramc.shared.history.defaults;

import fr.akiramc.shared.history.profile.defaults.HistoryJJKProfile;

import java.util.Collection;
import java.util.UUID;

public interface HistoryJJK extends HistoryUHC {
    Collection<HistoryJJKProfile> getProfiles();

    HistoryJJKProfile getProfile(UUID uniqueId);

    void addProfile(HistoryJJKProfile profile);

    void removeProfile(HistoryJJKProfile profile);
}
