package fr.akiramc.shared.history;

import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.io.IOException;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
public abstract class ClientHistoryProfile implements HistoryProfile {

    private UUID uniqueId;
    private HistoryRole role;

    public void writeData(ObjectDataOutput output) throws IOException {
        output.writeLong(uniqueId.getMostSignificantBits());
        output.writeLong(uniqueId.getLeastSignificantBits());
        output.writeInt(role.ordinal());
    }

    public void readData(ObjectDataInput input) throws IOException {
        uniqueId = new UUID(input.readLong(), input.readLong());
        role = HistoryRole.values()[input.readInt()];
    }

}
