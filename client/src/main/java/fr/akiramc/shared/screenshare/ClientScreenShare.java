package fr.akiramc.shared.screenshare;

import com.google.gson.annotations.SerializedName;
import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import fr.akiramc.shared.util.ObjectDataHelper;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.IOException;
import java.text.Normalizer;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ClientScreenShare implements ScreenShare, DataSerializable {
    @SerializedName("_id")
    private UUID player;

    private UUID from;
    private long addedAt;
    private ScreenSharePriority priority;
    private String note;

    public ClientScreenShare(UUID player, UUID from, ScreenSharePriority priority) {
        this.player = player;
        this.from = from;
        this.priority = priority;
        this.addedAt = System.currentTimeMillis();
        this.note = null;
    }

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        output.writeLong(player.getMostSignificantBits());
        output.writeLong(player.getLeastSignificantBits());

        output.writeLong(from.getMostSignificantBits());
        output.writeLong(from.getLeastSignificantBits());

        output.writeLong(addedAt);

        output.writeInt(priority.ordinal());

        ObjectDataHelper.writeString(output, note == null ? "$null$" : note);
    }

    @Override
    public void readData(ObjectDataInput input) throws IOException {
        player = new UUID(input.readLong(), input.readLong());
        from = new UUID(input.readLong(), input.readLong());
        addedAt = input.readLong();
        priority = ScreenSharePriority.values()[input.readInt()];

        String noteString = ObjectDataHelper.readString(input);
        if (noteString.equals("$null$")) {
            note = null;
        }
    }

    @Override
    public ScreenSharePriority getPriority() {
        return priority == null ? ScreenSharePriority.NORMAL : priority;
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
