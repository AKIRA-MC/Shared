package fr.akiramc.shared.profile.modules.history;

import java.util.Collection;
import java.util.UUID;

public interface ProfileHistory {

    Collection<UUID> getHistoryIds();

    void addHistoryId(UUID id);

    void removeHistoryId(UUID id);

}
