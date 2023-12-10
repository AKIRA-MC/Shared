package fr.akiramc.shared.history.profile.impl;

import com.google.gson.annotations.Expose;
import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import fr.akiramc.shared.history.profile.ClientHistoryProfile;
import fr.akiramc.shared.history.profile.defaults.HistoryUHCProfile;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.IOException;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ClientUHCHistoryProfile extends ClientHistoryProfile implements HistoryUHCProfile, DataSerializable {

    @Expose
    private UUID uniqueId;

    @Expose
    private int goldenAppleEaten = 0;

    @Expose
    private int arrowShot = 0;

    @Expose
    private int arrowHit = 0;

    @Expose
    private double damageTaken = 0D;

    @Expose
    private double damageDealt = 0D;

    @Expose
    private int kills = 0;

    @Expose
    private int assists = 0;

    @Expose
    private int minedDiamonds = 0;

    @Expose
    private int minedGold = 0;

    public ClientUHCHistoryProfile(UUID uniqueId) {
        this.uniqueId = uniqueId;
    }

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        output.writeLong(uniqueId.getMostSignificantBits());
        output.writeLong(uniqueId.getLeastSignificantBits());

        output.writeInt(goldenAppleEaten);
        output.writeInt(arrowShot);
        output.writeInt(arrowHit);
        output.writeDouble(damageTaken);
        output.writeDouble(damageDealt);
        output.writeInt(kills);
        output.writeInt(assists);
        output.writeInt(minedDiamonds);
        output.writeInt(minedGold);
    }

    @Override
    public void readData(ObjectDataInput input) throws IOException {
        uniqueId = new UUID(input.readLong(), input.readLong());

        goldenAppleEaten = input.readInt();
        arrowShot = input.readInt();
        arrowHit = input.readInt();
        damageTaken = input.readDouble();
        damageDealt = input.readDouble();
        kills = input.readInt();
        assists = input.readInt();
        minedDiamonds = input.readInt();
        minedGold = input.readInt();
    }
}
