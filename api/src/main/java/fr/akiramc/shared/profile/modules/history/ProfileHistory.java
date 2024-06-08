package fr.akiramc.shared.profile.modules.history;

import java.util.Collection;
import java.util.UUID;

/**
 * Contains the history of the player
 */
public interface ProfileHistory {
    /**
     * Returns the history ids of the player
     *
     * @return The history ids of the player
     */
    Collection<UUID> getHistoryIds();

    /**
     * Adds a history id to the player
     *
     * @param id The history id to add
     */
    void addHistoryId(UUID id);

    /**
     * Removes a history id from the player
     *
     * @param id The history id to remove
     */
    void removeHistoryId(UUID id);
}
