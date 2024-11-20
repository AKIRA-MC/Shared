package fr.akiramc.shared.errata;

import com.google.gson.annotations.SerializedName;
import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import fr.akiramc.shared.errata.alert.WrapperErrataAlert;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Data
@NoArgsConstructor
public class ErrataProfile implements DataSerializable {
    @SerializedName("_id")
    private UUID uniqueId;

    private Map<Long, WrapperErrataAlert> violations = new HashMap<>();

    private Map<Long, WrapperErrataAlert> punishments = new HashMap<>();

    public ErrataProfile(UUID uniqueId) {
        this.uniqueId = uniqueId;
    }

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        output.writeLong(uniqueId.getMostSignificantBits());
        output.writeLong(uniqueId.getLeastSignificantBits());

        output.writeInt(violations.size());
        for (Map.Entry<Long, WrapperErrataAlert> entry : violations.entrySet()) {
            output.writeLong(entry.getKey());
            entry.getValue().writeData(output);
        }

        output.writeInt(punishments.size());
        for (Map.Entry<Long, WrapperErrataAlert> entry : punishments.entrySet()) {
            output.writeLong(entry.getKey());
            entry.getValue().writeData(output);
        }
    }

    @Override
    public void readData(ObjectDataInput input) throws IOException {
        uniqueId = new UUID(input.readLong(), input.readLong());

        int violationsSize = input.readInt();
        for (int i = 0; i < violationsSize; i++) {
            long key = input.readLong();
            WrapperErrataAlert value = new WrapperErrataAlert();
            value.readData(input);
            violations.put(key, value);
        }

        int punishmentsSize = input.readInt();
        for (int i = 0; i < punishmentsSize; i++) {
            long key = input.readLong();
            WrapperErrataAlert value = new WrapperErrataAlert();
            value.readData(input);
            punishments.put(key, value);
        }
    }
}
