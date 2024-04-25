package fr.akiramc.shared.history.profile.impl;

import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import fr.akiramc.shared.history.profile.defaults.HistoryAllStarsProfile;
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
public class ClientHistoryAllStarsProfile extends ClientUHCHistoryProfile implements HistoryAllStarsProfile, HistoryRoleProfile, DataSerializable {
    private String roleName = "Aucun";
    private String campName = "Aucun";

    public ClientHistoryAllStarsProfile(UUID uniqueId) {
        super(uniqueId);
    }

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        super.writeData(output);

        ObjectDataHelper.writeString(output, roleName);
        ObjectDataHelper.writeString(output, campName);
    }

    @Override
    public void readData(ObjectDataInput input) throws IOException {
        super.readData(input);

        roleName = ObjectDataHelper.readString(input);
        campName = ObjectDataHelper.readString(input);
    }
}
