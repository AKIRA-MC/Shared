package fr.akiramc.shared.errata.alert.wrapper;

import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import fr.akiramc.shared.util.ObjectDataHelper;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.IOException;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class WrapperErrataCheck implements DataSerializable {
    private String friendlyName;

    private String identifier;

    private String name;

    private double punishThreshold;

    private String checkType;

    private double violations;

    private long currentTimestamp;

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        ObjectDataHelper.writeString(output, friendlyName);
        ObjectDataHelper.writeString(output, identifier);
        ObjectDataHelper.writeString(output, name);
        output.writeDouble(punishThreshold);
        ObjectDataHelper.writeString(output, checkType);
        output.writeDouble(violations);
        output.writeLong(currentTimestamp);
    }

    @Override
    public void readData(ObjectDataInput input) throws IOException {
        friendlyName = ObjectDataHelper.readString(input);
        identifier = ObjectDataHelper.readString(input);
        name = ObjectDataHelper.readString(input);
        punishThreshold = input.readDouble();
        checkType = ObjectDataHelper.readString(input);
        violations = input.readDouble();
        currentTimestamp = input.readLong();
    }
}
