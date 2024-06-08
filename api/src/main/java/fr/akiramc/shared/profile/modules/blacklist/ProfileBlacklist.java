package fr.akiramc.shared.profile.modules.blacklist;

import java.util.UUID;

/**
 * Represents a blacklisted profile.
 */
public interface ProfileBlacklist {
    /**
     * Returns the unique id of the blacklisted profile.
     *
     * @return The unique id of the blacklisted profile
     */
    UUID getUniqueId();

    /**
     * Returns the reason of the blacklist.
     *
     * @return The reason of the blacklist
     */
    String getReason();

    /**
     * Returns the executed time of the blacklist.
     *
     * @return The executed time of the blacklist
     */
    long getExecutedAt();
}
