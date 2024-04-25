package fr.akiramc.shared.history.impl;

import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import fr.akiramc.shared.history.defaults.HistoryWano;
import fr.akiramc.shared.history.profile.defaults.HistoryWanoProfile;
import fr.akiramc.shared.history.profile.impl.ClientHistoryWanoProfile;
import fr.akiramc.shared.history.profile.impl.ClientUHCHistoryProfile;
import fr.akiramc.shared.history.win.impl.ClientHistoryWanoWinData;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.io.IOException;
import java.util.*;

@Getter
@NoArgsConstructor
public class ClientHistoryWano extends ClientHistoryUHC implements HistoryWano, DataSerializable {
    private final Map<UUID, ClientHistoryWanoProfile> profiles = new HashMap<>();
    private final ClientHistoryWanoWinData winData = new ClientHistoryWanoWinData();

    public ClientHistoryWano(UUID hostUniqueId, String gameName) {
        super(hostUniqueId, gameName, -1, -1);
    }

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        super.writeData(output);

        output.writeInt(profiles.size());
        for (ClientUHCHistoryProfile profile : profiles.values()) {
            profile.writeData(output);
        }

        winData.writeData(output);
    }

    @Override
    public void readData(ObjectDataInput input) throws IOException {
        super.readData(input);

        int profilesSize = input.readInt();
        profiles.clear();
        for (int i = 0; i < profilesSize; i++) {
            ClientHistoryWanoProfile profile = new ClientHistoryWanoProfile();
            profile.readData(input);
            profiles.put(profile.getUniqueId(), profile);
        }

        winData.readData(input);
    }

    @Override
    public void addProfile(HistoryWanoProfile profile) {
        profiles.put(profile.getUniqueId(), (ClientHistoryWanoProfile) profile);
    }

    @Override
    public void removeProfile(HistoryWanoProfile profile) {
        profiles.remove(profile.getUniqueId());
    }

    @Override
    public HistoryWanoProfile createWanoProfile(UUID uniqueId) {
        return new ClientHistoryWanoProfile(uniqueId);
    }

    @Override
    public HistoryWanoProfile getProfile(UUID uniqueId) {
        return profiles.get(uniqueId);
    }

    @Override
    public Collection<HistoryWanoProfile> getProfiles() {
        return Collections.unmodifiableCollection(profiles.values());
    }

}
