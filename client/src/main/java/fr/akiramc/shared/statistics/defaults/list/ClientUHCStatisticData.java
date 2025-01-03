package fr.akiramc.shared.statistics.defaults.list;

import fr.akiramc.shared.statistics.ClientStatisticData;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.DataInput;
import java.io.DataOutput;

@Getter
@Setter
@NoArgsConstructor
public class ClientUHCStatisticData extends ClientStatisticData implements UHCStatisticData {
    @Override
    public void writeStatisticData(DataOutput output) {
    }

    @Override
    public void readStatisticData(DataInput input) {
    }

    @Override
    public String getName() {
        return "UHC";
    }
}
