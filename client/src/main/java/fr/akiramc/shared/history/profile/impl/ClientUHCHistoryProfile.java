package fr.akiramc.shared.history.profile.impl;

import com.google.gson.annotations.Expose;
import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import fr.akiramc.shared.history.data.ClientHistoryDeathData;
import fr.akiramc.shared.history.data.ClientHistoryKillData;
import fr.akiramc.shared.history.data.HistoryDeathData;
import fr.akiramc.shared.history.data.HistoryKillData;
import fr.akiramc.shared.history.profile.ClientHistoryProfile;
import fr.akiramc.shared.history.profile.defaults.HistoryUHCProfile;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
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

    @Expose
    private final List<ClientHistoryKillData> killsData = new ArrayList<>();

    @Expose
    private ClientHistoryDeathData deathData = new ClientHistoryDeathData();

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

        output.writeInt(killsData.size());
        for (ClientHistoryKillData killData : killsData) {
            killData.writeData(output);
        }

        if (deathData != null) {
            deathData.writeData(output);
        }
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

        killsData.clear();
        int size = input.readInt();
        for (int i = 0; i < size; i++) {
            ClientHistoryKillData killData = new ClientHistoryKillData();
            killData.readData(input);
            killsData.add(killData);
        }

        deathData = new ClientHistoryDeathData();
        deathData.readData(input);
    }

    @Override
    public List<HistoryKillData> getKillData() {
        return Collections.unmodifiableList(this.killsData);
    }

    @Override
    public void addKillData(UUID uniqueId, long time) {
        this.killsData.add(new ClientHistoryKillData(uniqueId, time));
    }

    @Override
    public void setDeathData(UUID uniqueId, long time) {
        this.deathData.setTime(time);
        this.deathData.setUniqueId(uniqueId);
    }

    @Override
    public boolean isDead() {
        return deathData.getTime() != -1;
    }
}
