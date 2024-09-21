package fr.akiramc.shared.match.profile;

import java.util.UUID;

/**
 * This interface is used to represent the profile of a player in the match system.
 */
public interface MatchProfile {
    /**
     * Returns the unique id of the player
     *
     * @return The unique id of the player
     */
    UUID getUniqueId();
}
