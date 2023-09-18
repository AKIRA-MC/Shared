package fr.akiramc.shared.profile.modules.blacklist;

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
public class ClientProfileBlacklist implements ProfileBlacklist, DataSerializable {
    private UUID uniqueId;
    private String reason;
    private long executedAt = System.currentTimeMillis();

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        output.writeLong(uniqueId.getMostSignificantBits());
        output.writeLong(uniqueId.getLeastSignificantBits());
        output.writeLong(executedAt);

        ObjectDataHelper.writeString(output, reason);
    }

    @Override
    public void readData(ObjectDataInput input) throws IOException {
        uniqueId = new UUID(input.readLong(), input.readLong());
        executedAt = input.readLong();

        reason = ObjectDataHelper.readString(input);
    }
}
