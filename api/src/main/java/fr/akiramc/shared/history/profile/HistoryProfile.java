package fr.akiramc.shared.history.profile;

import java.util.UUID;

/**
 * This interface is used to represent the profile of a player in the history system.
 */
public interface HistoryProfile {
    /**
     * Returns the unique id of the player
     *
     * @return The unique id of the player
     */
    UUID getUniqueId();
}
