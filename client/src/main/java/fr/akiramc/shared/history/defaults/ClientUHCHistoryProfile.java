package fr.akiramc.shared.history.defaults;

import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import fr.akiramc.shared.history.ClientHistoryProfile;
import fr.akiramc.shared.history.HistoryRole;
import lombok.Getter;
import lombok.Setter;

import java.io.IOException;
import java.util.UUID;

@Getter
@Setter
public class ClientUHCHistoryProfile extends ClientHistoryProfile implements UHCHistoryProfile, DataSerializable {

    private int kills = 0;
    private int deaths = 0;
    private long deathTime = -1;
    private int minedDiamonds = 0;
    private int minedGold = 0;

    public ClientUHCHistoryProfile(UUID uniqueId, HistoryRole role) {
        super(uniqueId, role);
    }

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        super.writeData(output);

        output.writeInt(kills);
        output.writeInt(deaths);
        output.writeLong(deathTime);
        output.writeInt(minedDiamonds);
        output.writeInt(minedGold);
    }

    @Override
    public void readData(ObjectDataInput input) throws IOException {
        super.readData(input);

        kills = input.readInt();
        deaths = input.readInt();
        deathTime = input.readLong();
        minedDiamonds = input.readInt();
        minedGold = input.readInt();
    }
}
