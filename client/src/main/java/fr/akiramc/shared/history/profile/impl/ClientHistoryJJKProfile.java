package fr.akiramc.shared.history.profile.impl;

import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import fr.akiramc.shared.history.profile.defaults.HistoryJJKProfile;
import fr.akiramc.shared.history.profile.defaults.HistoryRoleProfile;
import fr.akiramc.shared.util.ObjectDataHelper;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.IOException;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
public class ClientHistoryJJKProfile extends ClientHistoryUHCProfile implements HistoryJJKProfile, HistoryRoleProfile, DataSerializable {
    private int cursedSpiritsKills = 0;
    private int extensionsReceived = 0;
    private int extensionsGiven = 0;
    private int corpsesReported = 0;

    private String roleName = "Aucun";
    private String campName = "Aucun";

    public ClientHistoryJJKProfile(UUID uniqueId) {
        super(uniqueId);
    }

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        super.writeData(output);

        output.writeInt(cursedSpiritsKills);
        output.writeInt(extensionsReceived);
        output.writeInt(extensionsGiven);
        output.writeInt(corpsesReported);

        ObjectDataHelper.writeString(output, roleName);
        ObjectDataHelper.writeString(output, campName);
    }

    @Override
    public void readData(ObjectDataInput input) throws IOException {
        super.readData(input);

        cursedSpiritsKills = input.readInt();
        extensionsReceived = input.readInt();
        extensionsGiven = input.readInt();
        corpsesReported = input.readInt();

        roleName = ObjectDataHelper.readString(input);
        campName = ObjectDataHelper.readString(input);
    }
}
