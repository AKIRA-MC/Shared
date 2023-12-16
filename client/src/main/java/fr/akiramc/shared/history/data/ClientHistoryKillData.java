package fr.akiramc.shared.history.data;

import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.io.IOException;
import java.util.UUID;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class ClientHistoryKillData implements HistoryKillData, DataSerializable {

    private UUID uniqueId;
    private long time;

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        output.writeLong(uniqueId.getMostSignificantBits());
        output.writeLong(uniqueId.getLeastSignificantBits());

        output.writeLong(time);
    }

    @Override
    public void readData(ObjectDataInput input) throws IOException {
        uniqueId = new UUID(input.readLong(), input.readLong());

        time = input.readLong();
    }
}
