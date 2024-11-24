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
    @Override
    public void writeRolesData(DataOutput output) throws IOException {

    }

    @Override
    public void readRolesData(DataInput input) throws IOException {
    }

    @Override
    public String getName() {
        return "All Stars UHC";
    }
}
