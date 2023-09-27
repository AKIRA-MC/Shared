package fr.akiramc.shared.history.defaults.list;

import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import fr.akiramc.shared.history.HistoryRole;
import fr.akiramc.shared.history.defaults.ClientUHCHistoryProfile;
import fr.akiramc.shared.util.ObjectDataHelper;
import lombok.Getter;
import lombok.Setter;

import java.io.IOException;
import java.util.UUID;

@Getter
@Setter
public abstract class ClientJJKHistoryProfile extends ClientUHCHistoryProfile implements JJKHistoryProfile, DataSerializable {

    private String roleName = null;
    private String camp = null;

    private int corpsesReported = 0;
    private int cursedSpiritsKilled = 0;
    private int extensionsReceived = 0;
    private int extensionsGiven = 0;

    public ClientJJKHistoryProfile(UUID uniqueId, HistoryRole role) {
        super(uniqueId, role);
    }

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        super.writeData(output);

        ObjectDataHelper.writeString(output, roleName);
        ObjectDataHelper.writeString(output, camp);

        output.writeInt(corpsesReported);
        output.writeInt(cursedSpiritsKilled);
        output.writeInt(extensionsReceived);
        output.writeInt(extensionsGiven);
    }

    @Override
    public void readData(ObjectDataInput input) throws IOException {
        super.readData(input);

        roleName = ObjectDataHelper.readString(input);
        camp = ObjectDataHelper.readString(input);

        corpsesReported = input.readInt();
        cursedSpiritsKilled = input.readInt();
        extensionsReceived = input.readInt();
        extensionsGiven = input.readInt();
    }
}
