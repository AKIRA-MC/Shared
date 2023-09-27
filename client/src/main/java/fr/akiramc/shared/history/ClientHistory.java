package fr.akiramc.shared.history;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import fr.akiramc.shared.util.ObjectDataHelper;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.SneakyThrows;

import java.io.IOException;
import java.util.*;

@Getter
@Setter
@AllArgsConstructor
public class ClientHistory implements History, DataSerializable {

    @Expose
    @SerializedName("_id")
    private UUID id;

    @Expose
    private final Map<UUID, ClientHistoryProfile> historyProfiles = new HashMap<>();

    @Expose
    private long startedTime;

    @Expose
    private long endedTime;

    @Expose
    private final Set<UUID> spectators = new HashSet<>();

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        output.writeLong(id.getMostSignificantBits());
        output.writeLong(id.getLeastSignificantBits());

        output.writeLong(startedTime);
        output.writeLong(endedTime);

        output.writeInt(spectators.size());
        for (UUID spectator : spectators) {
            output.writeLong(spectator.getMostSignificantBits());
            output.writeLong(spectator.getLeastSignificantBits());
        }

        output.writeInt(historyProfiles.size());
        for (Map.Entry<UUID, ClientHistoryProfile> entry : historyProfiles.entrySet()) {
            UUID uuid = entry.getKey();

            output.writeLong(uuid.getMostSignificantBits());
            output.writeLong(uuid.getLeastSignificantBits());

            ObjectDataHelper.writeString(output, entry.getValue().getClass().getName());
            entry.getValue().writeData(output);
        }
    }

    @Override
    @SneakyThrows
    public void readData(ObjectDataInput input) throws IOException {
        id = new UUID(input.readLong(), input.readLong());

        startedTime = input.readLong();
        endedTime = input.readLong();

        int spectatorsSize = input.readInt();
        for (int i = 0; i < spectatorsSize; i++) {
            UUID spectator = new UUID(input.readLong(), input.readLong());
            this.spectators.add(spectator);
        }

        int size = input.readInt();
        for (int i = 0; i < size; i++) {
            UUID uuid = new UUID(input.readLong(), input.readLong());

            Class<? extends ClientHistoryProfile> clazz = Class.forName(ObjectDataHelper.readString(input)).asSubclass(ClientHistoryProfile.class);
            ClientHistoryProfile dataSerializable = clazz.getDeclaredConstructor().newInstance();
            dataSerializable.readData(input);

            this.historyProfiles.put(uuid, dataSerializable);
        }
    }

    @Override
    public void addSpectator(UUID spectator) {
        this.spectators.add(spectator);
    }

    @Override
    public void removeSpectator(UUID spectator) {
        this.spectators.remove(spectator);
    }

    @Override
    public Collection<HistoryProfile> getProfiles() {
        return Collections.unmodifiableCollection(historyProfiles.values());
    }

    @Override
    public HistoryProfile getProfile(UUID uniqueId) {
        return historyProfiles.get(uniqueId);
    }

    @Override
    public void addProfile(HistoryProfile profile) {
        historyProfiles.put(profile.getUniqueId(), (ClientHistoryProfile) profile);
    }

    @Override
    public void removeProfile(UUID uniqueId) {
        historyProfiles.remove(uniqueId);
    }
}
