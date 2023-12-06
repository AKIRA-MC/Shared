package fr.akiramc.shared.history.impl;

import com.google.gson.annotations.Expose;
import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import fr.akiramc.shared.history.ClientHistory;
import fr.akiramc.shared.history.defaults.UHCHistory;
import fr.akiramc.shared.history.profile.defaults.UHCHistoryProfile;
import fr.akiramc.shared.history.profile.impl.ClientUHCHistoryProfile;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.io.IOException;
import java.util.*;

@Getter
@NoArgsConstructor
public class ClientUHCHistory extends ClientHistory implements UHCHistory, DataSerializable {

    @Expose
    private final Map<UUID, ClientUHCHistoryProfile> profiles = new HashMap<>();

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        output.writeInt(profiles.size());
        for (ClientUHCHistoryProfile profile : profiles.values()) {
            profile.writeData(output);
        }
    }

    @Override
    public void readData(ObjectDataInput input) throws IOException {
        int profilesSize = input.readInt();
        profiles.clear();
        for (int i = 0; i < profilesSize; i++) {
            ClientUHCHistoryProfile profile = new ClientUHCHistoryProfile();
            profile.readData(input);
            profiles.put(profile.getUniqueId(), profile);
        }
    }

    @Override
    public void addProfile(UHCHistoryProfile profile) {
        profiles.put(profile.getUniqueId(), (ClientUHCHistoryProfile) profile);
    }

    @Override
    public void removeProfile(UHCHistoryProfile profile) {
        profiles.remove(profile.getUniqueId());
    }

    @Override
    public Collection<UHCHistoryProfile> getProfiles() {
        return Collections.unmodifiableCollection(profiles.values());
    }

}
