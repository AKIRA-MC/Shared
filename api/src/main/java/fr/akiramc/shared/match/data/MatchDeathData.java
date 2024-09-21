package fr.akiramc.shared.match.data;

import java.util.UUID;

/**
 * This interface is used to represent the data of a death in the match of a player.
 */
public interface MatchDeathData {
    /**
     * Returns the unique id of the dead player
     *
     * @return The unique id of the dead player
     */
    UUID getUniqueId();

    /**
     * Returns the time of the death
     *
     * @return The time of the death
     */
    long getTime();
}
