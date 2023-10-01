package fr.akiramc.shared.history.profile.defaults;

import com.google.gson.annotations.Expose;
import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import fr.akiramc.shared.history.profile.ClientHistoryProfile;
import fr.akiramc.shared.history.profile.defaults.UHCHistoryProfile;
import lombok.Getter;
import lombok.Setter;

import java.io.IOException;
import java.util.UUID;

@Getter
@Setter
public class ClientUHCHistoryProfile extends ClientHistoryProfile implements UHCHistoryProfile, DataSerializable {

    @Expose
    private int kills = 0;

    @Expose
    private int assists = 0;

    @Expose
    private long deathTime = -1;

    @Expose
    private int minedDiamonds = 0;

    @Expose
    private int minedGold = 0;

    public ClientUHCHistoryProfile(UUID uniqueId) {
        super(uniqueId);
    }

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        super.writeData(output);

        output.writeInt(kills);
        output.writeLong(deathTime);
        output.writeInt(minedDiamonds);
        output.writeInt(minedGold);
    }

    @Override
    public void readData(ObjectDataInput input) throws IOException {
        super.readData(input);

        kills = input.readInt();
        deathTime = input.readLong();
        minedDiamonds = input.readInt();
        minedGold = input.readInt();
    }
}
