package fr.akiramc.shared.errata.alert;

import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import fr.akiramc.shared.errata.alert.wrapper.WrapperErrataCheck;
import fr.akiramc.shared.errata.alert.wrapper.WrapperErrataUser;
import fr.akiramc.shared.util.ObjectDataHelper;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.IOException;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class WrapperErrataAlert implements DataSerializable {
    private WrapperErrataUser user;

    private WrapperErrataCheck check;

    private String details;

    private double violations;

    private double addedViolations;

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        user.writeData(output);

        check.writeData(output);

        ObjectDataHelper.writeString(output, details);
        output.writeDouble(violations);
        output.writeDouble(addedViolations);
    }

    @Override
    public void readData(ObjectDataInput input) throws IOException {
        user = new WrapperErrataUser();
        user.readData(input);

        check = new WrapperErrataCheck();
        check.readData(input);

        details = ObjectDataHelper.readString(input);
        violations = input.readDouble();
        addedViolations = input.readDouble();
    }
}
