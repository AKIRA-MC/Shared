package fr.akiramc.shared.profile.modules.friend;

import java.util.UUID;

public interface ProfileFriend {
    /**
     * @return The unique id of the friend
     */
    UUID getUniqueId();

    /**
     * @return The date when the player was added as friend
     */
    long getFriendSince();
}
