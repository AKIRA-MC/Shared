package fr.akiramc.shared.profile.modules.friend;

import java.util.Collection;
import java.util.UUID;

/**
 * Represents the friends of a profile
 */
public interface ProfileFriends {
    /**
     * Returns the friends of the player
     *
     * @return The friends of the player
     */
    Collection<ProfileFriend> getFriends();

    /**
     * Returns the friend requests of the player
     *
     * @return The friend requests of the player
     */
    Collection<UUID> getFriendRequests();

    /**
     * Adds a player as friend
     *
     * @param uuid The unique id of the player to add as friend
     */
    void addFriend(UUID uuid);

    /**
     * Removes a player as friend
     *
     * @param uuid The unique id of the player to remove as friend
     */
    void removeFriend(UUID uuid);

    /**
     * Adds a player as friend request
     *
     * @param uuid The unique id of the player to add as friend request
     */
    void addFriendRequest(UUID uuid);

    /**
     * Removes a player as friend request
     *
     * @param uuid The unique id of the player to remove as friend request
     */
    void removeFriendRequest(UUID uuid);

    /**
     * Returns if the player is a friend
     *
     * @param uuid The unique id of the player to check
     * @return If the player is a friend
     */
    boolean isFriend(UUID uuid);

    /**
     * Returns if the player has a friend request
     *
     * @param uuid The unique id of the player to check
     * @return If the player has a friend request
     */
    boolean hasFriendRequest(UUID uuid);

    /**
     * Returns the friend of the player
     *
     * @param uuid The unique id of the player to get
     * @return The friend
     */
    ProfileFriend getFriend(UUID uuid);
}
