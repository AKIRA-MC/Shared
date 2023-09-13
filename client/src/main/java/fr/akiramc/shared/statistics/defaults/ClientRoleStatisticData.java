package fr.akiramc.shared.statistics.defaults;

import fr.akiramc.shared.statistics.ClientStatisticData;
import fr.akiramc.shared.util.ObjectDataHelper;
import lombok.NoArgsConstructor;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

@NoArgsConstructor
public abstract class ClientRoleStatisticData extends ClientStatisticData implements RoleStatisticData {
    private final List<String> roles = new ArrayList<>();

    @Override
    public Collection<String> getRoles() {
        return Collections.unmodifiableCollection(roles);
    }

    @Override
    public void addRole(String role) {
        roles.add(role);
    }

    public abstract void writeRolesData(DataOutput output) throws IOException;

    public abstract void readRolesData(DataInput input) throws IOException;

    @Override
    public final void writeStatisticData(DataOutput output) throws IOException {
        output.writeInt(roles.size());

        for (String role : roles) {
            ObjectDataHelper.writeString(output, role);
        }

        this.writeRolesData(output);
    }

    @Override
    public final void readStatisticData(DataInput input) throws IOException {
        int size = input.readInt();

        for (int i = 0; i < size; i++) {
            roles.add(ObjectDataHelper.readString(input));
        }

        this.readRolesData(input);
    }
}
