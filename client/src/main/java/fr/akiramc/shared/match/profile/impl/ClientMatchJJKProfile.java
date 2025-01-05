package fr.akiramc.shared.match.profile.impl;

import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import fr.akiramc.shared.match.profile.defaults.MatchJJKProfile;
import fr.akiramc.shared.match.profile.defaults.MatchRoleProfile;
import fr.akiramc.shared.util.ObjectDataHelper;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.IOException;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
public class ClientMatchJJKProfile extends ClientMatchUHCProfile implements MatchJJKProfile, MatchRoleProfile, DataSerializable {
    private int cursedSpiritsKills = 0;
    private int extensionsReceived = 0;
    private int extensionsGiven = 0;
    private int corpsesReported = 0;

    private String roleName = null;

    public ClientMatchJJKProfile(UUID uniqueId) {
        super(uniqueId);
    }

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        super.writeData(output);

        output.writeInt(cursedSpiritsKills);
        output.writeInt(extensionsReceived);
        output.writeInt(extensionsGiven);
        output.writeInt(corpsesReported);

        ObjectDataHelper.writeString(output, roleName == null ? "$undefined" : roleName);
    }

    @Override
    public void readData(ObjectDataInput input) throws IOException {
        super.readData(input);

        cursedSpiritsKills = input.readInt();
        extensionsReceived = input.readInt();
        extensionsGiven = input.readInt();
        corpsesReported = input.readInt();

        String roleName = ObjectDataHelper.readString(input);
        this.roleName = roleName.equals("$undefined") ? null : roleName;
    }

    @Override
    public boolean hasRole() {
        return roleName != null;
    }
}
