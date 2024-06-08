package fr.akiramc.shared.profile.modules.blacklist;

import java.util.Collection;
import java.util.UUID;

/**
 * Represents the blacklists of a profile.
 */
public interface ProfileBlacklists {
    /**
     * Returns the blacklisted players.
     *
     * @return The blacklisted players
     */
    Collection<ProfileBlacklist> getBlacklistedPlayers();

    /**
     * Add a profile blacklist to the blacklists.
     *
     * @param profileBlacklist The profile blacklist to add
     */
    void addBlacklist(ProfileBlacklist profileBlacklist);

    /**
     * Remove a profile blacklist from the blacklists.
     *
     * @param profileBlacklist The profile blacklist to delete
     */
    void deleteBlacklist(ProfileBlacklist profileBlacklist);

    /**
     * Get the blacklist of a player, if the player is not blacklisted, it will return null
     *
     * @param uniqueId The unique id of the player
     * @return The blacklist of the player
     */
    ProfileBlacklist getBlacklist(UUID uniqueId);
}
