package fr.akiramc.shared.history.data;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import fr.akiramc.shared.history.ClientHistory;
import fr.akiramc.shared.history.History;
import fr.akiramc.shared.history.HistoryType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.SneakyThrows;

import java.io.IOException;
import java.util.UUID;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class ClientHistoryData<T extends ClientHistory> implements HistoryData<T>, DataSerializable {

    @Expose
    @SerializedName("_id")
    private UUID id;

    @Expose
    private HistoryType type;

    @Expose
    private T history;

    @Expose
    private long time;

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        output.writeLong(id.getMostSignificantBits());
        output.writeLong(id.getLeastSignificantBits());

        output.writeLong(time);

        output.writeInt(type.ordinal());

        history.writeData(output);
    }

    @Override
    @SneakyThrows
    public void readData(ObjectDataInput input) throws IOException {
        id = new UUID(input.readLong(), input.readLong());

        time = input.readLong();

        type = HistoryType.values()[input.readInt()];

        history = (T) type.getClientHistoryClass().getDeclaredConstructor().newInstance();
        history.readData(input);
    }
}
