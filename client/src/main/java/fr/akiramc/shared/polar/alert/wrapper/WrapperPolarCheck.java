package fr.akiramc.shared.polar.alert.wrapper;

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
public class WrapperPolarCheck implements DataSerializable {
    private String friendlyName;

    private String name;

    private boolean cloudCheck;

    private double punishThreshold;

    private double violations;

    private long currentTimestamp;

    private String details;

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        ObjectDataHelper.writeString(output, friendlyName);
        ObjectDataHelper.writeString(output, name);
        output.writeBoolean(cloudCheck);
        output.writeDouble(punishThreshold);
        output.writeDouble(violations);
        output.writeLong(currentTimestamp);
        ObjectDataHelper.writeString(output, details);
    }

    @Override
    public void readData(ObjectDataInput input) throws IOException {
        friendlyName = ObjectDataHelper.readString(input);
        name = ObjectDataHelper.readString(input);
        cloudCheck = input.readBoolean();
        punishThreshold = input.readDouble();
        violations = input.readDouble();
        currentTimestamp = input.readLong();
        details = ObjectDataHelper.readString(input);
    }
}
