package fr.akiramc.shared.profile.practice;

import com.google.gson.annotations.SerializedName;
import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import fr.akiramc.shared.profile.practice.statistics.WrapperPracticeStatisticData;
import fr.akiramc.shared.util.ObjectDataHelper;
import lombok.Getter;
import lombok.Setter;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Getter
@Setter
public class WrapperProfileData implements DataSerializable {
    @SerializedName("_id")
    protected UUID uniqueId;
    protected String name;

    protected final Map<String, WrapperPracticeStatisticData> rankedStatistics = new HashMap<>();

    protected int globalWinStreak = 0;
    protected int globalHighestWinStreak = 0;

    protected long playTime = 0L;

    private PracticeSeason getCurrentSeason() {
        return PracticeSeason.values()[PracticeSeason.values().length - 1];
    }

    public int getMatches() {
        int matches = 0;

        for (String ladder : getCurrentSeason().getLadders()) {
            if (rankedStatistics.containsKey(ladder)) {
                matches += rankedStatistics.get(ladder).getMatches();
            }
        }

        return matches;
    }

    public int getWins() {
        int wins = 0;

        for (String ladder : getCurrentSeason().getLadders()) {
            if (rankedStatistics.containsKey(ladder)) {
                wins += rankedStatistics.get(ladder).getWins();
            }
        }

        return wins;
    }

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        output.writeLong(uniqueId.getMostSignificantBits());
        output.writeLong(uniqueId.getLeastSignificantBits());
        ObjectDataHelper.writeString(output, name);
        output.writeInt(rankedStatistics.size());
        for (Map.Entry<String, WrapperPracticeStatisticData> entry : rankedStatistics.entrySet()) {
            ObjectDataHelper.writeString(output, entry.getKey());
            entry.getValue().writeData(output);
        }
        output.writeInt(globalWinStreak);
        output.writeInt(globalHighestWinStreak);
        output.writeLong(playTime);
    }

    @Override
    public void readData(ObjectDataInput input) throws IOException {
        uniqueId = new UUID(input.readLong(), input.readLong());
        name = ObjectDataHelper.readString(input);
        int size = input.readInt();
        for (int i = 0; i < size; i++) {
            String key = ObjectDataHelper.readString(input);
            WrapperPracticeStatisticData value = new WrapperPracticeStatisticData();
            value.readData(input);
            rankedStatistics.put(key, value);
        }
        globalWinStreak = input.readInt();
        globalHighestWinStreak = input.readInt();
        playTime = input.readLong();
    }
}
