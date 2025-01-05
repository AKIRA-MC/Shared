package fr.akiramc.shared.match.profile.impl;

import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import fr.akiramc.shared.match.profile.defaults.MatchASProfile;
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
public class ClientMatchASProfile extends ClientMatchUHCProfile implements MatchASProfile, MatchRoleProfile, DataSerializable {
    private String roleName = null;

    public ClientMatchASProfile(UUID uniqueId) {
        super(uniqueId);
    }

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        super.writeData(output);

        output.writeBoolean(roleName != null);
        if (roleName != null) {
            ObjectDataHelper.writeString(output, roleName);
        }
    }

    @Override
    public void readData(ObjectDataInput input) throws IOException {
        super.readData(input);

        roleName = input.readBoolean() ? ObjectDataHelper.readString(input) : null;
    }

    @Override
    public boolean hasRole() {
        return roleName != null;
    }
}
