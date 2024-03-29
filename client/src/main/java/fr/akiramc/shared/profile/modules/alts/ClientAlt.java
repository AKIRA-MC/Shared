package fr.akiramc.shared.profile.modules.alts;

import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import fr.akiramc.shared.util.ObjectDataHelper;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

import java.io.IOException;
import java.util.UUID;

@Getter
@NoArgsConstructor
public class ClientAlt implements Alt, DataSerializable {
    private UUID uniqueId;
    private String matchedIp;
    private long matchedTime = System.currentTimeMillis();

    public ClientAlt(UUID uniqueId, String matchedIp) {
        this.uniqueId = uniqueId;
        this.matchedIp = matchedIp;
    }

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        output.writeLong(this.uniqueId.getMostSignificantBits());
        output.writeLong(this.uniqueId.getLeastSignificantBits());

        ObjectDataHelper.writeString(output, this.matchedIp);

        output.writeLong(this.matchedTime);
    }

    @Override
    public void readData(ObjectDataInput input) throws IOException {
        this.uniqueId = new UUID(input.readLong(), input.readLong());
        this.matchedIp = ObjectDataHelper.readString(input);
        this.matchedTime = input.readLong();
    }
}
