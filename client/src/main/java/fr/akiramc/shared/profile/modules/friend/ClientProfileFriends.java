package fr.akiramc.shared.profile.modules.friend;

import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import lombok.NoArgsConstructor;

import java.io.IOException;
import java.util.*;

@NoArgsConstructor
public class ClientProfileFriends implements ProfileFriends, DataSerializable {
    private final List<ClientProfileFriend> friends = new ArrayList<>();
    private final List<UUID> friendRequests = new ArrayList<>();

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        output.writeInt(friends.size());
        for (ClientProfileFriend friend : friends) {
            friend.writeData(output);
        }

        output.writeInt(friendRequests.size());
        for (UUID friendRequest : friendRequests) {
            output.writeLong(friendRequest.getMostSignificantBits());
            output.writeLong(friendRequest.getLeastSignificantBits());
        }
    }

    @Override
    public void readData(ObjectDataInput objectDataInput) throws IOException {
        int size = objectDataInput.readInt();
        for (int i = 0; i < size; i++) {
            ClientProfileFriend friend = new ClientProfileFriend();
            friend.readData(objectDataInput);

            friends.add(friend);
        }

        size = objectDataInput.readInt();
        for (int i = 0; i < size; i++) {
            friendRequests.add(new UUID(objectDataInput.readLong(), objectDataInput.readLong()));
        }

    }

    @Override
    public Collection<ProfileFriend> getFriends() {
        return Collections.unmodifiableCollection(friends);
    }

    @Override
    public Collection<UUID> getFriendRequests() {
        return Collections.unmodifiableCollection(friendRequests);
    }

    @Override
    public void addFriend(UUID uuid) {
        this.friends.add(new ClientProfileFriend(uuid, System.currentTimeMillis()));
    }

    @Override
    public void removeFriend(UUID uuid) {
        this.friends.removeIf(friend -> friend.getUniqueId().equals(uuid));
    }

    @Override
    public void addFriendRequest(UUID uuid) {
        this.friendRequests.add(uuid);
    }

    @Override
    public void removeFriendRequest(UUID uuid) {
        this.friendRequests.remove(uuid);
    }

    @Override
    public boolean isFriend(UUID uuid) {
        return friends.stream().anyMatch(profile -> profile.getUniqueId().equals(uuid));
    }

    @Override
    public boolean hasFriendRequest(UUID uuid) {
        return friendRequests.contains(uuid);
    }

    @Override
    public ProfileFriend getFriend(UUID uuid) {
        return friends.stream().filter(profile -> profile.getUniqueId().equals(uuid)).findFirst().orElse(null);
    }
}
