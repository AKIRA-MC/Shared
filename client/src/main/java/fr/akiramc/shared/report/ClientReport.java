package fr.akiramc.shared.report;

import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import fr.akiramc.shared.util.ObjectDataHelper;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.io.IOException;
import java.util.UUID;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class ClientReport implements Report, DataSerializable {

    private UUID uniqueId;
    private UUID reporter;
    private UUID reported;
    private String reason;
    private long creationTime;

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        output.writeLong(uniqueId.getMostSignificantBits());
        output.writeLong(uniqueId.getLeastSignificantBits());

        output.writeLong(reporter.getMostSignificantBits());
        output.writeLong(reporter.getLeastSignificantBits());

        output.writeLong(reported.getMostSignificantBits());
        output.writeLong(reported.getLeastSignificantBits());

        ObjectDataHelper.writeString(output, reason);
        output.writeLong(creationTime);
    }

    @Override
    public void readData(ObjectDataInput input) throws IOException {
        uniqueId = new UUID(input.readLong(), input.readLong());
        reporter = new UUID(input.readLong(), input.readLong());
        reported = new UUID(input.readLong(), input.readLong());
        reason = ObjectDataHelper.readString(input);
        creationTime = input.readLong();
    }
}
