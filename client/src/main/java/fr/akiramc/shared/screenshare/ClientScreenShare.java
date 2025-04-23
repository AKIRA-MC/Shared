package fr.akiramc.shared.screenshare;

import com.google.gson.annotations.SerializedName;
import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.io.IOException;
import java.util.UUID;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class ClientScreenShare implements ScreenShare, DataSerializable {
    @SerializedName("_id")
    private UUID player;

    private UUID from;
    private long addedAt;

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        output.writeLong(player.getMostSignificantBits());
        output.writeLong(player.getLeastSignificantBits());

        output.writeLong(from.getMostSignificantBits());
        output.writeLong(from.getLeastSignificantBits());

        output.writeLong(addedAt);
    }

    @Override
    public void readData(ObjectDataInput input) throws IOException {
        player = new UUID(input.readLong(), input.readLong());
        from = new UUID(input.readLong(), input.readLong());
        addedAt = input.readLong();
    }

    @Override
    public int hashCode() {
        return player.hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ClientScreenShare that = (ClientScreenShare) obj;
        return player.equals(that.player);
    }
}
