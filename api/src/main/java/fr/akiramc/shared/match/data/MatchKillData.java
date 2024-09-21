package fr.akiramc.shared.match.data;

import java.util.UUID;

public interface MatchKillData {
    /**
     * Returns the unique id of the killed player
     *
     * @return The unique id of the killer
     */
    UUID getUniqueId();

    /**
     * Returns the time of the kill
     *
     * @return The time of the kill
     */
    long getTime();
}
