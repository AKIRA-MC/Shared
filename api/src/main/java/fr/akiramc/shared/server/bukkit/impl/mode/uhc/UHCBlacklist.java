package fr.akiramc.shared.server.bukkit.impl.mode.uhc;

import java.util.UUID;

/**
 * Represents the data of a UHC blacklist
 */
public interface UHCBlacklist {
    /**
     * Returns the unique identifier of the player
     *
     * @return The unique identifier of the player
     */
    UUID getUniqueId();

    /**
     * Returns the reason for the blacklist
     *
     * @return The reason for the blacklist
     */
    String getReason();

    /**
     * Returns the time the player was blacklisted in milliseconds
     *
     * @return The time the player was blacklisted in milliseconds
     */
    long getExecutedAt();
}
