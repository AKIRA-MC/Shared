package fr.akiramc.shared.profile.modules.match;

import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;

import java.io.IOException;
import java.util.*;

public class ClientProfileMatch implements ProfileMatch, DataSerializable {
    private final List<UUID> matchIds = new ArrayList<>();

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        output.writeInt(matchIds.size());
        for (UUID matchId : matchIds) {
            output.writeLong(matchId.getMostSignificantBits());
            output.writeLong(matchId.getLeastSignificantBits());
        }
    }

    @Override
    public void readData(ObjectDataInput input) throws IOException {
        this.matchIds.clear();

        int size = input.readInt();
        for (int i = 0; i < size; i++) {
            UUID matchId = new UUID(input.readLong(), input.readLong());
            this.matchIds.add(matchId);
        }
    }

    @Override
    public Collection<UUID> getMatchIds() {
        return Collections.unmodifiableList(matchIds);
    }

    @Override
    public void addMatchId(UUID id) {
        matchIds.add(id);
    }

    @Override
    public void removeMatchId(UUID id) {
        matchIds.remove(id);
    }
}
