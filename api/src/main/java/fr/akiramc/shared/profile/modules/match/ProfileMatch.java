package fr.akiramc.shared.profile.modules.match;

import java.util.Collection;
import java.util.UUID;

/**
 * Contains the match of the player
 */
public interface ProfileMatch {
    /**
     * Returns the match ids of the player
     *
     * @return The match ids of the player
     */
    Collection<UUID> getMatchIds();

    /**
     * Adds a match id to the player
     *
     * @param id The match id to add
     */
    void addMatchId(UUID id);

    /**
     * Removes a match id from the player
     *
     * @param id The match id to remove
     */
    void removeMatchId(UUID id);
}
