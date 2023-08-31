package fr.akiramc.shared.profile.modules.twofactor;

import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import fr.akiramc.shared.util.ObjectDataHelper;
import lombok.Getter;
import lombok.Setter;

import java.io.IOException;

@Setter
@Getter
public class ClientProfile2fa implements Profile2fa, DataSerializable {

    private String allowedIp = "";
    private boolean enabled = false;
    private String secretKey = "";

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        output.writeBoolean(enabled);
        ObjectDataHelper.writeString(output, secretKey);
        ObjectDataHelper.writeString(output, allowedIp);
    }

    @Override
    public void readData(ObjectDataInput input) throws IOException {
        enabled = input.readBoolean();
        secretKey = ObjectDataHelper.readString(input);
        allowedIp = ObjectDataHelper.readString(input);
    }
}
