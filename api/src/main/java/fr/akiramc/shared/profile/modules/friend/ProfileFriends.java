package fr.akiramc.shared.profile.modules.friend;

import java.util.Collection;
import java.util.UUID;

public interface ProfileFriends {
    /**
     * @return The friends of the player
     */
    Collection<ProfileFriend> getFriends();

    /**
     * @return The friend requests of the player
     */
    Collection<UUID> getFriendRequests();

    /**
     * @param uuid The unique id of the player to add as friend
     */
    void addFriend(UUID uuid);

    /**
     * @param uuid The unique id of the player to remove as friend
     */
    void removeFriend(UUID uuid);

    /**
     * @param uuid The unique id of the player to add as friend request
     */
    void addFriendRequest(UUID uuid);

    /**
     * @param uuid The unique id of the player to remove as friend request
     */
    void removeFriendRequest(UUID uuid);

    /**
     * @param uuid The unique id of the player to check
     * @return If the player is a friend
     */
    boolean isFriend(UUID uuid);

    /**
     * @param uuid The unique id of the player to check
     * @return If the player has a friend request
     */
    boolean hasFriendRequest(UUID uuid);

    /**
     * @param uuid The unique id of the player to get
     * @return The friend
     */
    ProfileFriend getFriend(UUID uuid);
}
