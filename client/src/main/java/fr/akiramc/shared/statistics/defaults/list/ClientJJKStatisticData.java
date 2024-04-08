package fr.akiramc.shared.statistics.defaults.list;

import com.google.gson.annotations.Expose;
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
public class ClientJJKStatisticData extends ClientRoleStatisticData implements JJKStatisticData {
    private int cursedSpiritsKills = 0;
    private int extensionsReceived = 0;
    private int extensionsGiven = 0;
    private int corpsesReported = 0;
    private float damageDealt = 0;
    private float damageTaken = 0;

    @Override
    public void writeRolesData(DataOutput output) throws IOException {
        output.writeInt(cursedSpiritsKills);
        output.writeInt(extensionsReceived);
        output.writeInt(extensionsGiven);
        output.writeInt(corpsesReported);
    }

    @Override
    public void readRolesData(DataInput input) throws IOException {
        cursedSpiritsKills = input.readInt();
        extensionsReceived = input.readInt();
        extensionsGiven = input.readInt();
        corpsesReported = input.readInt();
    }

    @Override
    public String getName() {
        return "Jujutsu Kaisen UHC";
    }
}
