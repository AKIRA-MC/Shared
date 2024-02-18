package fr.akiramc.shared.statistics.model;

import com.google.gson.annotations.SerializedName;
import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import fr.akiramc.shared.statistics.defaults.list.ClientJJKStatisticData;
import fr.akiramc.shared.statistics.defaults.list.JJKStatisticData;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Getter
@NoArgsConstructor
public class ClientStatisticModel implements StatisticModel, DataSerializable {
    @SerializedName("_id")
    private UUID playerId;

    // todo rename on database (maybe, this is season 0)
    private ClientJJKStatisticData roleJJKData;

    private final Map<Integer, ClientJJKStatisticData> roleJJKSeasonData = new HashMap<>();

    public ClientStatisticModel(UUID playerId) {
        this.playerId = playerId;

        roleJJKData = new ClientJJKStatisticData();
    }

    @Override
    public JJKStatisticData getRoleJJKData(int season) {
        if (season == 0) {
            if (this.roleJJKData == null) {
                this.roleJJKData = new ClientJJKStatisticData();
            }

            return roleJJKData;
        } else {
            ClientJJKStatisticData data = roleJJKSeasonData.get(season);
            if (data == null) {
                data = new ClientJJKStatisticData();
                roleJJKSeasonData.put(season, data);
            }
            return data;
        }
    }

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        output.writeLong(playerId.getMostSignificantBits());
        output.writeLong(playerId.getLeastSignificantBits());

        roleJJKData.writeData(output);

        output.writeInt(roleJJKSeasonData.size());
        for (Map.Entry<Integer, ClientJJKStatisticData> entry : roleJJKSeasonData.entrySet()) {
            output.writeInt(entry.getKey());
            entry.getValue().writeData(output);
        }
    }

    @Override
    public void readData(ObjectDataInput objectDataInput) throws IOException {
        playerId = new UUID(objectDataInput.readLong(), objectDataInput.readLong());

        roleJJKData = new ClientJJKStatisticData();
        roleJJKData.readData(objectDataInput);

        int size = objectDataInput.readInt();
        for (int i = 0; i < size; i++) {
            int key = objectDataInput.readInt();
            ClientJJKStatisticData value = new ClientJJKStatisticData();
            value.readData(objectDataInput);
            roleJJKSeasonData.put(key, value);
        }
    }
}
