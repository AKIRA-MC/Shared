package fr.akiramc.shared.history.impl;

import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import fr.akiramc.shared.history.defaults.HistoryAllStars;
import fr.akiramc.shared.history.profile.defaults.HistoryAllStarsProfile;
import fr.akiramc.shared.history.profile.impl.ClientHistoryAllStarsProfile;
import fr.akiramc.shared.history.profile.impl.ClientUHCHistoryProfile;
import fr.akiramc.shared.history.win.impl.ClientHistoryAllStarsWinData;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.io.IOException;
import java.util.*;

@Getter
@NoArgsConstructor
public class ClientHistoryAllStars extends ClientHistoryUHC implements HistoryAllStars, DataSerializable {
    private final Map<UUID, ClientHistoryAllStarsProfile> profiles = new HashMap<>();
    private final ClientHistoryAllStarsWinData winData = new ClientHistoryAllStarsWinData();

    public ClientHistoryAllStars(UUID hostUniqueId, String gameName) {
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
            ClientHistoryAllStarsProfile profile = new ClientHistoryAllStarsProfile();
            profile.readData(input);
            profiles.put(profile.getUniqueId(), profile);
        }

        winData.readData(input);
    }

    @Override
    public void addProfile(HistoryAllStarsProfile profile) {
        profiles.put(profile.getUniqueId(), (ClientHistoryAllStarsProfile) profile);
    }

    @Override
    public void removeProfile(HistoryAllStarsProfile profile) {
        profiles.remove(profile.getUniqueId());
    }

    @Override
    public HistoryAllStarsProfile createAllStarsProfile(UUID uniqueId) {
        return new ClientHistoryAllStarsProfile(uniqueId);
    }

    @Override
    public HistoryAllStarsProfile getProfile(UUID uniqueId) {
        return profiles.get(uniqueId);
    }

    @Override
    public Collection<HistoryAllStarsProfile> getProfiles() {
        return Collections.unmodifiableCollection(profiles.values());
    }

}
