package fr.akiramc.shared.history.win;

import com.google.gson.annotations.Expose;
import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;

import java.io.IOException;
import java.util.*;

public class ClientHistoryWinData implements HistoryWinData, DataSerializable {

    @Expose
    private final List<UUID> winners = new ArrayList<>();

    @Override
    public Collection<UUID> getWinners() {
        return Collections.unmodifiableCollection(winners);
    }

    @Override
    public void addWinner(UUID winner) {
        if (!winners.contains(winner)) {
            winners.add(winner);
        }
    }

    @Override
    public void removeWinner(UUID winner) {
        winners.remove(winner);
    }

    @Override
    public void addAllWinners(Set<UUID> winners) {
        this.winners.addAll(winners);
    }

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        output.writeInt(winners.size());
        for (UUID winner : winners) {
            output.writeLong(winner.getMostSignificantBits());
            output.writeLong(winner.getLeastSignificantBits());
        }
    }

    @Override
    public void readData(ObjectDataInput input) throws IOException {
        int size = input.readInt();
        for (int i = 0; i < size; i++) {
            winners.add(new UUID(input.readLong(), input.readLong()));
        }
    }
}
