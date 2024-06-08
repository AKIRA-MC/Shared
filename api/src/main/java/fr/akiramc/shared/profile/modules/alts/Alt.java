package fr.akiramc.shared.profile.modules.alts;

import java.util.UUID;

/**
 * Represents an alt of a player.
 */
public interface Alt {
    /**
     * Returns the unique id of the alt.
     *
     * @return The unique id of the alt
     */
    UUID getUniqueId();

    /**
     * Returns the name of the alt.
     *
     * @return The matched ip of the alt
     */
    String getMatchedIp();

    /**
     * Returns the name of the alt.
     *
     * @return The matched name of the alt
     */
    long getMatchedTime();
}
