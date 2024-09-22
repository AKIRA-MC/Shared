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
    private final List<RoleInfo> roles = new ArrayList<>();

    @Override
    public Collection<RoleInfo> getRoles() {
        return Collections.unmodifiableCollection(roles);
    }

    public List<RoleInfo> getRolesList() {
        return roles;
    }

    @Override
    public void addRole(RoleInfo role) {
        roles.add(role);
    }

    public abstract void writeRolesData(DataOutput output) throws IOException;

    public abstract void readRolesData(DataInput input) throws IOException;

    @Override
    public final void writeStatisticData(DataOutput output) throws IOException {
        output.writeInt(roles.size());

        for (RoleInfo role : roles) {
            this.writeRoleInfo(output, role);
        }

        this.writeRolesData(output);
    }

    @Override
    public final void readStatisticData(DataInput input) throws IOException {
        int size = input.readInt();

        for (int i = 0; i < size; i++) {
            RoleInfo roleInfo = new RoleInfo();
            this.readRoleInfo(input, roleInfo);

            this.addRole(roleInfo);
        }

        this.readRolesData(input);
    }

    private void writeRoleInfo(DataOutput output, RoleInfo roleInfo) throws IOException {
        ObjectDataHelper.writeString(output, roleInfo.getCampName());
        ObjectDataHelper.writeString(output, roleInfo.getRoleName());
    }

    private void readRoleInfo(DataInput input, RoleInfo roleInfo) throws IOException {
        roleInfo.setCampName(ObjectDataHelper.readString(input));
        roleInfo.setRoleName(ObjectDataHelper.readString(input));
    }
}
