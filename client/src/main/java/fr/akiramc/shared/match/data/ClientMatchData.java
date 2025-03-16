package fr.akiramc.shared.match.data;

import com.google.gson.annotations.SerializedName;
import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import fr.akiramc.shared.API;
import fr.akiramc.shared.match.ClientMatch;
import fr.akiramc.shared.mode.Mode;
import fr.akiramc.shared.mode.statistics.ModeStatistics;
import fr.akiramc.shared.util.ObjectDataHelper;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.SneakyThrows;

import java.io.IOException;
import java.util.UUID;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class ClientMatchData<T extends ClientMatch> implements MatchData<T>, DataSerializable {
    @SerializedName("_id")
    private UUID id;

    private String modeId;
    private T match;
    private long time;

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        output.writeLong(id.getMostSignificantBits());
        output.writeLong(id.getLeastSignificantBits());

        output.writeLong(time);

        ObjectDataHelper.writeString(output, modeId);

        match.writeData(output);
    }

    @Override
    @SneakyThrows
    public void readData(ObjectDataInput input) throws IOException {
        id = new UUID(input.readLong(), input.readLong());

        time = input.readLong();

        modeId = ObjectDataHelper.readString(input);

        Mode mode = API.getModeHandler().getMode(modeId);
        ModeStatistics statistics = mode.getStatistics();

        match = (T) statistics.getMatchClass().getDeclaredConstructor().newInstance();
        match.readData(input);
    }
}
