package fr.akiramc.shared.profile.modules.staff;

import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import lombok.Getter;
import lombok.Setter;

import java.io.IOException;

@Getter
@Setter
public class ClientProfileStaff implements ProfileStaff, DataSerializable {
    private boolean staff = false;
    private boolean staffChat = true;
    private boolean vanish = false;
    private boolean socialSpy = false;

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        output.writeBoolean(staff);
        output.writeBoolean(staffChat);
        output.writeBoolean(vanish);
        output.writeBoolean(socialSpy);
    }

    @Override
    public void readData(ObjectDataInput input) throws IOException {
        staff = input.readBoolean();
        staffChat = input.readBoolean();
        vanish = input.readBoolean();
        socialSpy = input.readBoolean();
    }
}
