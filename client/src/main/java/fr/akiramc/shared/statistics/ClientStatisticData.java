package fr.akiramc.shared.statistics;

import com.google.gson.annotations.Expose;
import fr.akiramc.shared.util.ObjectDataHelper;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.util.*;

@Getter
@Setter
@NoArgsConstructor
public abstract class ClientStatisticData implements StatisticData {
    private int deaths = 0;
    private int matches = 0;
    private int wins = 0;
    private int highestKills = 0;
    private long fastestMatch = -1L;
    private long longestMatch = -1L;
    private long playTime = 0L;
    private double damageDealt = 0;
    private double damageTaken = 0;
    private Map<UUID, Integer> playerDeaths = new HashMap<>();
    private Map<UUID, Integer> playerKills = new HashMap<>();

    @Override
    public int getKills() {
        int i = 0;

        for (Map.Entry<UUID, Integer> entry : playerKills.entrySet()) {
            i += entry.getValue();
        }
        return i;
    }

    @Override
    public int getLosses() {
        return matches - wins;
    }

    public abstract void writeStatisticData(DataOutput output) throws IOException;

    public abstract void readStatisticData(DataInput input) throws IOException;

    public final void writeData(DataOutput output) throws IOException {
        output.writeInt(deaths);
        output.writeInt(matches);
        output.writeInt(wins);
        output.writeInt(highestKills);
        output.writeLong(fastestMatch);
        output.writeLong(longestMatch);
        output.writeLong(playTime);
        output.writeDouble(damageDealt);
        output.writeDouble(damageTaken);

        output.writeInt(playerDeaths.size());
        for (Map.Entry<UUID, Integer> deathEntry : playerDeaths.entrySet()) {
            UUID key = deathEntry.getKey();
            output.writeLong(key.getMostSignificantBits());
            output.writeLong(key.getLeastSignificantBits());
            output.writeInt(deathEntry.getValue());
        }

        output.writeInt(playerKills.size());
        for (Map.Entry<UUID, Integer> killEntry : playerKills.entrySet()) {
            UUID key = killEntry.getKey();
            output.writeLong(key.getMostSignificantBits());
            output.writeLong(key.getLeastSignificantBits());
            output.writeInt(killEntry.getValue());
        }

        this.writeStatisticData(output);
    }

    public final void readData(DataInput input) throws IOException {
        deaths = input.readInt();
        matches = input.readInt();
        wins = input.readInt();
        highestKills = input.readInt();
        fastestMatch = input.readLong();
        longestMatch = input.readLong();
        playTime = input.readLong();
        damageDealt = input.readDouble();
        damageTaken = input.readDouble();

        int playerDeathsSize = input.readInt();
        for (int i = 0; i < playerDeathsSize; i++) {
            UUID key = new UUID(input.readLong(), input.readLong());
            playerDeaths.put(key, input.readInt());
        }

        int playerKillsSize = input.readInt();
        for (int i = 0; i < playerKillsSize; i++) {
            UUID key = new UUID(input.readLong(), input.readLong());
            playerKills.put(key, input.readInt());
        }

        this.readStatisticData(input);
    }

    @Override
    public void addPlayerDeath(UUID playerDeath) {
        playerDeaths.put(playerDeath, playerDeaths.getOrDefault(playerDeath, 0) + 1);
    }

    @Override
    public int getPlayerDeaths(UUID playerDeath) {
        return this.playerDeaths.getOrDefault(playerDeath, 0);
    }

    @Override
    public Collection<UUID> getPlayerDeaths() {
        return Collections.unmodifiableCollection(playerDeaths.keySet());
    }

    @Override
    public void addPlayerKill(UUID playerKill) {
        playerKills.put(playerKill, playerKills.getOrDefault(playerKill, 0) + 1);
    }

    @Override
    public int getPlayerKills(UUID playerKill) {
        return this.playerKills.getOrDefault(playerKill, 0);
    }

    @Override
    public Collection<UUID> getPlayerKills() {
        return Collections.unmodifiableCollection(playerKills.keySet());
    }
}
