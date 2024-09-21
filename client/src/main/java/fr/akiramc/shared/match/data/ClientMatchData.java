package fr.akiramc.shared.match.data;

import com.google.gson.annotations.SerializedName;
import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import fr.akiramc.shared.match.ClientMatch;
import fr.akiramc.shared.match.MatchType;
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

    private MatchType type;
    private T match;
    private long time;

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        output.writeLong(id.getMostSignificantBits());
        output.writeLong(id.getLeastSignificantBits());

        output.writeLong(time);

        output.writeInt(type.ordinal());

        match.writeData(output);
    }

    @Override
    @SneakyThrows
    public void readData(ObjectDataInput input) throws IOException {
        id = new UUID(input.readLong(), input.readLong());

        time = input.readLong();

        type = MatchType.values()[input.readInt()];

        match = (T) type.getMatchClass().getDeclaredConstructor().newInstance();
        match.readData(input);
    }
}
