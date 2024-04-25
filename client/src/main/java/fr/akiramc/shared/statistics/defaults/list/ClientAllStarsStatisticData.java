package fr.akiramc.shared.statistics.defaults.list;

import fr.akiramc.shared.statistics.defaults.ClientRoleStatisticData;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;

@Getter
@Setter
@NoArgsConstructor
public class ClientAllStarsStatisticData extends ClientRoleStatisticData implements AllStarsStatisticData {
    private float damageDealt = 0;
    private float damageTaken = 0;

    @Override
    public void writeRolesData(DataOutput output) throws IOException {
        output.writeFloat(damageDealt);
        output.writeFloat(damageTaken);
    }

    @Override
    public void readRolesData(DataInput input) throws IOException {
        damageDealt = input.readFloat();
        damageTaken = input.readFloat();
    }

    @Override
    public String getName() {
        return "All Stars UHC";
    }
}
