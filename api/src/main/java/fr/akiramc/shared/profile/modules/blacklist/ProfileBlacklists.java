package fr.akiramc.shared.profile.modules.blacklist;

import java.util.Collection;
import java.util.UUID;

public interface ProfileBlacklists {
    /**
     * @return The blacklisted players
     */
    Collection<ProfileBlacklist> getBlacklistedPlayers();

    /**
     * @param profileBlacklist The profile blacklist to add
     */
    void addBlacklist(ProfileBlacklist profileBlacklist);

    /**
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
