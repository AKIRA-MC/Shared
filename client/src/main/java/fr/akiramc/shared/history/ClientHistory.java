package fr.akiramc.shared.history;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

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

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {

        output.writeLong(id.getMostSignificantBits());
        output.writeLong(id.getLeastSignificantBits());

        output.writeLong(startedTime);
        output.writeLong(endedTime);

        output.writeInt(historyProfiles.size());
        for (Map.Entry<UUID, ClientHistoryProfile> entry : historyProfiles.entrySet()) {
            output.writeLong(entry.getKey().getMostSignificantBits());
            output.writeLong(entry.getKey().getLeastSignificantBits());

            // TODO write history profile
        }
    }

    @Override
    public void readData(ObjectDataInput input) throws IOException {

            id = new UUID(input.readLong(), input.readLong());

            startedTime = input.readLong();
            endedTime = input.readLong();

            int size = input.readInt();
            for (int i = 0; i < size; i++) {
                UUID uuid = new UUID(input.readLong(), input.readLong());
                // TODO read history profile
            }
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
