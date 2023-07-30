package fr.rhodless.shared.punishment;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import fr.rhodless.shared.util.ObjectDataHelper;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.io.IOException;
import java.util.UUID;

@Getter
@NoArgsConstructor
public class ClientPunishmentModification implements PunishmentModification, DataSerializable {
    @Expose
    @SerializedName("_id")
    private UUID id = UUID.randomUUID();

    @Expose
    private UUID modifier;

    @Expose
    private String reason;

    @Expose
    private long creationTime = System.currentTimeMillis();

    @Expose
    private long newDuration;

    @Expose
    private long lastDuration;

    public ClientPunishmentModification(UUID modifier, String reason, long newDuration, long lastDuration) {
        this.modifier = modifier;
        this.reason = reason;
        this.newDuration = newDuration;
        this.lastDuration = lastDuration;
    }

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        output.writeLong(id.getMostSignificantBits());
        output.writeLong(id.getLeastSignificantBits());

        output.writeLong(modifier.getMostSignificantBits());
        output.writeLong(modifier.getLeastSignificantBits());

        ObjectDataHelper.writeString(output, reason);
        output.writeLong(creationTime);
        output.writeLong(newDuration);
        output.writeLong(lastDuration);
    }

    @Override
    public void readData(ObjectDataInput input) throws IOException {
        id = new UUID(input.readLong(), input.readLong());
        modifier = new UUID(input.readLong(), input.readLong());
        reason = ObjectDataHelper.readString(input);
        creationTime = input.readLong();
        newDuration = input.readLong();
        lastDuration = input.readLong();
    }
}
