package fr.akiramc.shared.profile.modules.history;

import java.util.Collection;
import java.util.UUID;

public interface ProfileHistory {
    /**
     * @return The history ids of the player
     */
    Collection<UUID> getHistoryIds();

    /**
     * @param id The history id to add
     */
    void addHistoryId(UUID id);

    /**
     * @param id The history id to remove
     */
    void removeHistoryId(UUID id);
}
