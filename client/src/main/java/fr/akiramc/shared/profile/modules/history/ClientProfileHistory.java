package fr.akiramc.shared.profile.modules.history;

import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;

import java.io.IOException;
import java.util.*;

public class ClientProfileHistory implements ProfileHistory, DataSerializable {

    private final List<UUID> historyIds = new ArrayList<>();

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        output.writeInt(historyIds.size());
        for (UUID historyId : historyIds) {
            output.writeLong(historyId.getMostSignificantBits());
            output.writeLong(historyId.getLeastSignificantBits());
        }
    }

    @Override
    public void readData(ObjectDataInput input) throws IOException {
        this.historyIds.clear();

        int size = input.readInt();
        for (int i = 0; i < size; i++) {
            UUID historyId = new UUID(input.readLong(), input.readLong());
            this.historyIds.add(historyId);
        }
    }

    @Override
    public Collection<UUID> getHistoryIds() {
        return Collections.unmodifiableList(historyIds);
    }

    @Override
    public void addHistoryId(UUID id) {
        historyIds.add(id);
    }

    @Override
    public void removeHistoryId(UUID id) {
        historyIds.remove(id);
    }
}
