package fr.akiramc.shared.match.profile.impl;

import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import fr.akiramc.shared.match.data.ClientMatchDeathData;
import fr.akiramc.shared.match.data.ClientMatchKillData;
import fr.akiramc.shared.match.data.MatchKillData;
import fr.akiramc.shared.match.profile.ClientMatchProfile;
import fr.akiramc.shared.match.profile.defaults.MatchUHCProfile;
import fr.akiramc.shared.util.ObjectDataHelper;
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
public class ClientMatchUHCProfile extends ClientMatchProfile implements MatchUHCProfile, DataSerializable {
    private final List<ClientMatchKillData> killsData = new ArrayList<>();

    private String teamName = null;

    private int goldenAppleEaten = 0;
    private int arrowShot = 0;
    private int arrowHit = 0;

    private double damageTaken = 0D;
    private double damageDealt = 0D;

    private int kills = 0;
    private int assists = 0;
    private int minedDiamonds = 0;
    private int minedGold = 0;

    private ClientMatchDeathData deathData = new ClientMatchDeathData();

    public ClientMatchUHCProfile(UUID uniqueId) {
        super(uniqueId);
    }

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        output.writeLong(uniqueId.getMostSignificantBits());
        output.writeLong(uniqueId.getLeastSignificantBits());

        ObjectDataHelper.writeString(output, teamName == null ? "$undefined" : teamName);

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
        for (ClientMatchKillData killData : killsData) {
            killData.writeData(output);
        }

        if (deathData != null) {
            deathData.writeData(output);
        }
    }

    @Override
    public void readData(ObjectDataInput input) throws IOException {
        uniqueId = new UUID(input.readLong(), input.readLong());

        String teamName = ObjectDataHelper.readString(input);
        this.teamName = teamName.equals("$undefined") ? null : teamName;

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
            ClientMatchKillData killData = new ClientMatchKillData();
            killData.readData(input);
            killsData.add(killData);
        }

        deathData = new ClientMatchDeathData();
        deathData.readData(input);
    }

    @Override
    public boolean hasTeam() {
        return teamName != null;
    }

    @Override
    public List<MatchKillData> getKillData() {
        return Collections.unmodifiableList(this.killsData);
    }

    @Override
    public void addKillData(UUID uniqueId, long time) {
        this.killsData.add(new ClientMatchKillData(uniqueId, time));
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
