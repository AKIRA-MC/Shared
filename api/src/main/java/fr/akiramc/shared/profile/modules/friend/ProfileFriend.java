package fr.akiramc.shared.profile.modules.friend;

import java.util.UUID;

/**
 * Represents a friend of a profile
 */
public interface ProfileFriend {
    /**
     * Returns the unique id of the friend
     *
     * @return The unique id of the friend
     */
    UUID getUniqueId();

    /**
     * Returns the date when the player was added as friend
     *
     * @return The date when the player was added as friend
     */
    long getFriendSince();
}
