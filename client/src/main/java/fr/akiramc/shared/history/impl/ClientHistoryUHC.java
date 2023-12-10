package fr.akiramc.shared.history.impl;

import com.google.gson.annotations.Expose;
import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import fr.akiramc.shared.history.ClientHistory;
import fr.akiramc.shared.history.defaults.HistoryUHC;
import fr.akiramc.shared.history.win.ClientHistoryWinData;
import fr.akiramc.shared.util.ObjectDataHelper;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.IOException;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ClientHistoryUHC extends ClientHistory implements HistoryUHC, DataSerializable {

    @Expose
    private UUID hostUniqueId;

    @Expose
    private String gameName = "UHC";

    @Expose
    private long startTime = -1;

    @Expose
    private long endTime = -1;

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        output.writeLong(hostUniqueId.getMostSignificantBits());
        output.writeLong(hostUniqueId.getLeastSignificantBits());

        ObjectDataHelper.writeString(output, gameName);

        output.writeLong(startTime);
        output.writeLong(endTime);
    }

    @Override
    public void readData(ObjectDataInput input) throws IOException {
        hostUniqueId = new UUID(input.readLong(), input.readLong());

        gameName = ObjectDataHelper.readString(input);

        startTime = input.readLong();
        endTime = input.readLong();
    }

    @Override
    public long getDuration() {
        return endTime - startTime;
    }
}
