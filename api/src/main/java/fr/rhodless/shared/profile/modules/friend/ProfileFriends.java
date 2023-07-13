package fr.rhodless.shared.profile.modules.friend;

import java.util.Collection;
import java.util.UUID;

public interface ProfileFriends {
    Collection<ProfileFriend> getFriends();

    Collection<UUID> getFriendRequests();

    void addFriend(UUID uuid);

    void removeFriend(UUID uuid);

    void addFriendRequest(UUID uuid);

    void removeFriendRequest(UUID uuid);

    boolean isFriend(UUID uuid);

    boolean hasFriendRequest(UUID uuid);

    ProfileFriend getFriend(UUID uuid);
}
