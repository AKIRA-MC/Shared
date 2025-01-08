package fr.akiramc.shared.statistics.model;

import com.google.gson.annotations.SerializedName;
import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import fr.akiramc.shared.statistics.ClientStatisticData;
import fr.akiramc.shared.statistics.StatisticData;
import fr.akiramc.shared.statistics.defaults.list.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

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
    // update: do not rename unless you want to break the db
    @Setter
    private ClientJJKStatisticData roleJJKData;

    private final Map<Integer, ClientJJKStatisticData> roleJJKSeasonData = new HashMap<>();
    private final Map<Integer, ClientWanoStatisticData> roleWanoSeasonData = new HashMap<>();
    private final Map<Integer, ClientAllStarsStatisticData> roleAllStarsSeasonData = new HashMap<>();
    private final Map<Integer, ClientUHCStatisticData> classicSeasonData = new HashMap<>();
    private final Map<Integer, ClientUHCStatisticData> taupeGunSeasonData = new HashMap<>();
    private final Map<Integer, ClientUHCStatisticData> switchSeasonData = new HashMap<>();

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
    public UHCStatisticData getClassicData(int season) {
        if (season == 0) {
            return null;
        }

        ClientUHCStatisticData data = classicSeasonData.get(season);
        if (data == null) {
            data = new ClientUHCStatisticData();
            classicSeasonData.put(season, data);
        }

        return data;
    }

    @Override
    public UHCStatisticData getTaupeGunData(int season) {
        if (season == 0) {
            return null;
        }

        ClientUHCStatisticData data = taupeGunSeasonData.get(season);
        if (data == null) {
            data = new ClientUHCStatisticData();
            taupeGunSeasonData.put(season, data);
        }

        return data;
    }

    @Override
    public UHCStatisticData getSwitchData(int season) {
        if (season == 0) {
            return null;
        }

        ClientUHCStatisticData data = switchSeasonData.get(season);
        if (data == null) {
            data = new ClientUHCStatisticData();
            switchSeasonData.put(season, data);
        }

        return data;
    }

    @Override
    public AllStarsStatisticData getRoleAllStarsData(int season) {
        if (season == 0) {
            return null;
        }

        ClientAllStarsStatisticData data = roleAllStarsSeasonData.get(season);
        if (data == null) {
            data = new ClientAllStarsStatisticData();
            roleAllStarsSeasonData.put(season, data);
        }
        return data;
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

        output.writeInt(roleWanoSeasonData.size());
        for (Map.Entry<Integer, ClientWanoStatisticData> entry : roleWanoSeasonData.entrySet()) {
            output.writeInt(entry.getKey());
            entry.getValue().writeData(output);
        }

        output.writeInt(roleAllStarsSeasonData.size());
        for (Map.Entry<Integer, ClientAllStarsStatisticData> entry : roleAllStarsSeasonData.entrySet()) {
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

        size = objectDataInput.readInt();
        for (int i = 0; i < size; i++) {
            int key = objectDataInput.readInt();
            ClientWanoStatisticData value = new ClientWanoStatisticData();
            value.readData(objectDataInput);
            roleWanoSeasonData.put(key, value);
        }

        size = objectDataInput.readInt();
        for (int i = 0; i < size; i++) {
            int key = objectDataInput.readInt();
            ClientAllStarsStatisticData value = new ClientAllStarsStatisticData();
            value.readData(objectDataInput);
            roleAllStarsSeasonData.put(key, value);
        }
    }
}
