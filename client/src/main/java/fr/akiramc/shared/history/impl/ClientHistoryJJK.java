package fr.akiramc.shared.history.impl;

import com.google.gson.annotations.Expose;
import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import fr.akiramc.shared.history.defaults.HistoryJJK;
import fr.akiramc.shared.history.profile.defaults.HistoryJJKProfile;
import fr.akiramc.shared.history.profile.impl.ClientHistoryJJKProfile;
import fr.akiramc.shared.history.profile.impl.ClientUHCHistoryProfile;
import fr.akiramc.shared.history.win.impl.ClientHistoryJJKWinData;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.io.IOException;
import java.util.*;

@Getter
@NoArgsConstructor
public class ClientHistoryJJK extends ClientHistoryUHC implements HistoryJJK, DataSerializable {

    public ClientHistoryJJK(UUID hostUniqueId, String gameName) {
        super(hostUniqueId, gameName, -1, -1);
    }

    @Expose
    private final Map<UUID, ClientHistoryJJKProfile> profiles = new HashMap<>();

    @Expose
    private final ClientHistoryJJKWinData winData = new ClientHistoryJJKWinData();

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
            ClientHistoryJJKProfile profile = new ClientHistoryJJKProfile();
            profile.readData(input);
            profiles.put(profile.getUniqueId(), profile);
        }

        winData.readData(input);
    }

    @Override
    public void addProfile(HistoryJJKProfile profile) {
        profiles.put(profile.getUniqueId(), (ClientHistoryJJKProfile) profile);
    }

    @Override
    public void removeProfile(HistoryJJKProfile profile) {
        profiles.remove(profile.getUniqueId());
    }

    @Override
    public HistoryJJKProfile createJJKProfile(UUID uniqueId) {
        return new ClientHistoryJJKProfile(uniqueId);
    }

    @Override
    public HistoryJJKProfile getProfile(UUID uniqueId) {
        return profiles.get(uniqueId);
    }

    @Override
    public Collection<HistoryJJKProfile> getProfiles() {
        return Collections.unmodifiableCollection(profiles.values());
    }

}
