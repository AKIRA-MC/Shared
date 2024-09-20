package fr.akiramc.shared.history.win.impl;

import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import fr.akiramc.shared.history.win.ClientHistoryWinData;
import fr.akiramc.shared.history.win.defaults.HistoryRoleWinData;
import fr.akiramc.shared.util.ObjectDataHelper;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.IOException;

@Getter
@Setter
@NoArgsConstructor
public class ClientHistoryRoleWinData extends ClientHistoryWinData implements HistoryRoleWinData, DataSerializable {
    private String campName = "§8Inconnu";

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        super.writeData(output);

        ObjectDataHelper.writeString(output, campName);
    }

    @Override
    public void readData(ObjectDataInput input) throws IOException {
        super.readData(input);

        campName = ObjectDataHelper.readString(input);
    }
}
