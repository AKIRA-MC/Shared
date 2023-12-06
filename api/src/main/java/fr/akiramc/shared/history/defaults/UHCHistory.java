package fr.akiramc.shared.history.defaults;

import fr.akiramc.shared.history.History;
import fr.akiramc.shared.history.profile.defaults.UHCHistoryProfile;

import java.util.Collection;

public interface UHCHistory extends History {
    Collection<UHCHistoryProfile> getProfiles();

    void addProfile(UHCHistoryProfile profile);

    void removeProfile(UHCHistoryProfile profile);
}
