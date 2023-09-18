package fr.akiramc.shared.profile.modules.blacklist;

import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;

import java.io.IOException;
import java.util.*;

public class ClientProfileBlacklists implements ProfileBlacklists, DataSerializable {
    private final List<ClientProfileBlacklist> blacklists = new ArrayList<>();

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        output.writeInt(blacklists.size());
        for (ClientProfileBlacklist blacklist : blacklists) {
            blacklist.writeData(output);
        }
    }

    @Override
    public void readData(ObjectDataInput input) throws IOException {
        this.blacklists.clear();

        int size = input.readInt();
        for (int i = 0; i < size; i++) {
            ClientProfileBlacklist blacklist = new ClientProfileBlacklist();
            blacklist.readData(input);

            this.blacklists.add(blacklist);
        }
    }

    @Override
    public void addBlacklist(ProfileBlacklist profileBlacklist) {
        this.blacklists.add((ClientProfileBlacklist) profileBlacklist);
    }

    @Override
    public void deleteBlacklist(ProfileBlacklist profileBlacklist) {
        this.blacklists.remove((ClientProfileBlacklist) profileBlacklist);
    }

    @Override
    public ProfileBlacklist getBlacklist(UUID uniqueId) {
        for (ClientProfileBlacklist blacklist : blacklists) {
            if (blacklist.getUniqueId().equals(uniqueId)) {
                return blacklist;
            }
        }

        return null;
    }

    @Override
    public Collection<ProfileBlacklist> getBlacklistedPlayers()  {
        return Collections.unmodifiableList(blacklists);
    }
}
