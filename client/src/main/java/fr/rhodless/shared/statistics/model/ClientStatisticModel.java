package fr.rhodless.shared.statistics.model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import fr.rhodless.shared.statistics.defaults.list.ClientJJKStatisticData;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.io.IOException;
import java.util.UUID;

@Getter
@NoArgsConstructor
public class ClientStatisticModel implements StatisticModel, DataSerializable {
    @Expose
    @SerializedName("_id")
    private UUID playerId;

    @Expose
    private ClientJJKStatisticData roleJJKData;

    public ClientStatisticModel(UUID playerId) {
        this.playerId = playerId;

        roleJJKData = new ClientJJKStatisticData();
    }

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        output.writeLong(playerId.getMostSignificantBits());
        output.writeLong(playerId.getLeastSignificantBits());

        roleJJKData.writeData(output);
    }

    @Override
    public void readData(ObjectDataInput objectDataInput) throws IOException {
        playerId = new UUID(objectDataInput.readLong(), objectDataInput.readLong());

        roleJJKData = new ClientJJKStatisticData();
        roleJJKData.readData(objectDataInput);
    }
}
