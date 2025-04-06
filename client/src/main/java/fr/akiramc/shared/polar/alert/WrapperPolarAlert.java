package fr.akiramc.shared.polar.alert;

import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import fr.akiramc.shared.polar.alert.wrapper.WrapperPolarCheck;
import fr.akiramc.shared.polar.alert.wrapper.WrapperPolarUser;
import fr.akiramc.shared.util.ObjectDataHelper;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.IOException;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class WrapperPolarAlert implements DataSerializable {
    private WrapperPolarUser user;

    private WrapperPolarCheck check;

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        user.writeData(output);

        check.writeData(output);
    }

    @Override
    public void readData(ObjectDataInput input) throws IOException {
        user = new WrapperPolarUser();
        user.readData(input);

        check = new WrapperPolarCheck();
        check.readData(input);
    }
}
