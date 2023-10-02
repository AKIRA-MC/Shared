package fr.akiramc.shared.history.profile.defaults.list;

import com.google.gson.annotations.Expose;
import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import fr.akiramc.shared.history.profile.defaults.ClientUHCHistoryProfile;
import fr.akiramc.shared.util.ObjectDataHelper;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.IOException;
import java.util.UUID;

@Getter
@Setter
public class ClientJJKHistoryProfile extends ClientUHCHistoryProfile implements JJKHistoryProfile, DataSerializable {

    @Expose
    private String roleName;

    @Expose
    private String camp;

    @Expose
    private int corpsesReported = 0;

    @Expose
    private int cursedSpiritsKilled = 0;

    @Expose
    private int extensionsReceived = 0;

    @Expose
    private int extensionsGiven = 0;

    public ClientJJKHistoryProfile(UUID uniqueId) {
        super(uniqueId);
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
