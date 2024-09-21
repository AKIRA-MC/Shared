package fr.akiramc.shared.match.impl;

import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import fr.akiramc.shared.match.ClientMatch;
import fr.akiramc.shared.match.defaults.MatchUHC;
import fr.akiramc.shared.match.profile.impl.ClientMatchUHCProfile;
import fr.akiramc.shared.match.win.ClientMatchWinData;
import fr.akiramc.shared.util.ObjectDataHelper;
import lombok.*;

import java.io.IOException;
import java.util.*;

@Getter
@Setter
@NoArgsConstructor
public class ClientMatchUHC<P extends ClientMatchUHCProfile, W extends ClientMatchWinData> extends ClientMatch implements MatchUHC<P, W>, DataSerializable {
    protected transient Class<P> profileClass;
    protected transient Class<W> winDataClass;

    private UUID hostUniqueId;
    private String gameName = "UHC";

    private long startTime = -1;
    private long endTime = -1;

    private Map<UUID, P> profiles = new HashMap<>();
    private W winData = null;

    @SneakyThrows
    public ClientMatchUHC(UUID hostUniqueId, Class<P> profileClass, Class<W> winDataClass) {
        this.profileClass = profileClass;
        this.winDataClass = winDataClass;
        this.hostUniqueId = hostUniqueId;
        this.winData = winDataClass.getConstructor().newInstance();
    }

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        output.writeLong(hostUniqueId.getMostSignificantBits());
        output.writeLong(hostUniqueId.getLeastSignificantBits());

        ObjectDataHelper.writeString(output, gameName);

        output.writeLong(startTime);
        output.writeLong(endTime);

        output.writeInt(profiles.size());
        for (P profile : profiles.values()) {
            profile.writeData(output);
        }

        winData.writeData(output);
    }

    @Override
    @SneakyThrows
    public void readData(ObjectDataInput input) throws IOException {
        hostUniqueId = new UUID(input.readLong(), input.readLong());

        gameName = ObjectDataHelper.readString(input);

        startTime = input.readLong();
        endTime = input.readLong();

        int profilesSize = input.readInt();
        profiles.clear();
        for (int i = 0; i < profilesSize; i++) {
            P profile = profileClass.getConstructor().newInstance();
            profile.readData(input);
            profiles.put(profile.getUniqueId(), profile);
        }

        winData = winDataClass.getConstructor().newInstance();
        winData.readData(input);
    }

    @Override
    public long getDuration() {
        return endTime - startTime;
    }

    @Override
    public Collection<P> getProfiles() {
        return Collections.unmodifiableCollection(profiles.values());
    }

    @Override
    @SneakyThrows
    public P createProfile(UUID uniqueId) {
        return profileClass.getConstructor(UUID.class).newInstance(uniqueId);
    }

    @Override
    public P getProfile(UUID uniqueId) {
        return this.profiles.get(uniqueId);
    }

    @Override
    public void addProfile(P profile) {
        this.profiles.put(profile.getUniqueId(), profile);
    }

    @Override
    public void removeProfile(P profile) {
        this.profiles.remove(profile.getUniqueId());
    }
}
