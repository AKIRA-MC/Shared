package fr.akiramc.shared.match.profile.impl;

import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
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
public class ClientMatchRoleProfile extends ClientMatchUHCProfile implements MatchRoleProfile, DataSerializable {
    private String roleName = null;

    public ClientMatchRoleProfile(UUID uniqueId) {
        super(uniqueId);
    }

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        super.writeData(output);


        ObjectDataHelper.writeString(output, roleName == null ? "$undefined" : roleName);
    }

    @Override
    public void readData(ObjectDataInput input) throws IOException {
        super.readData(input);

        String roleName = ObjectDataHelper.readString(input);
        this.roleName = roleName.equals("$undefined") ? null : roleName;
    }

    @Override
    public boolean hasRole() {
        return roleName != null;
    }
}
