package fr.rhodless.shared.statistics;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import fr.rhodless.shared.util.ObjectDataHelper;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
public abstract class ClientStatisticData implements StatisticData {
    @Expose
    private int deaths = 0;

    @Expose
    private int matches = 0;

    @Expose
    private int wins = 0;

    @Expose
    private int killStreak = 0;

    @Expose
    private int highestKillStreak = 0;

    @Expose
    private int highestKills = 0;

    @Expose
    private long fastestMatch = -1L;

    @Expose
    private long longestMatch = -1L;

    @Expose
    private long playTime = 0L;

    @Expose
    private List<String> playerDeaths = new ArrayList<>();

    @Expose
    private List<String> playerKills = new ArrayList<>();

    @Override
    public int getKills() {
        return playerKills.size();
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
        output.writeInt(killStreak);
        output.writeInt(highestKillStreak);
        output.writeInt(highestKills);
        output.writeLong(fastestMatch);
        output.writeLong(longestMatch);
        output.writeLong(playTime);

        output.writeInt(playerDeaths.size());
        for (String death : playerDeaths) {
            ObjectDataHelper.writeString(output, death);
        }

        output.writeInt(playerKills.size());
        for (String kill : playerKills) {
            ObjectDataHelper.writeString(output, kill);
        }

        this.writeStatisticData(output);
    }

    public final void readData(DataInput input) throws IOException {
        deaths = input.readInt();
        matches = input.readInt();
        wins = input.readInt();
        killStreak = input.readInt();
        highestKillStreak = input.readInt();
        highestKills = input.readInt();
        fastestMatch = input.readLong();
        longestMatch = input.readLong();
        playTime = input.readLong();

        int playerDeathsSize = input.readInt();
        for (int i = 0; i < playerDeathsSize; i++) {
            playerDeaths.add(ObjectDataHelper.readString(input));
        }

        int playerKillsSize = input.readInt();
        for (int i = 0; i < playerKillsSize; i++) {
            playerKills.add(ObjectDataHelper.readString(input));
        }

        this.readStatisticData(input);
    }

    @Override
    public void addPlayerDeath(String playerDeath) {
        playerDeaths.add(playerDeath);
    }

    @Override
    public void addPlayerKill(String playerKill) {
        playerKills.add(playerKill);
    }
}
