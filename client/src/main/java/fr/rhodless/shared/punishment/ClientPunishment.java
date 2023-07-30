package fr.rhodless.shared.punishment;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import fr.rhodless.shared.util.ObjectDataHelper;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.IOException;
import java.util.*;

@Getter
@Setter
@NoArgsConstructor
public class ClientPunishment implements Punishment, DataSerializable {
    @Expose
    @SerializedName("_id")
    private UUID id = UUID.randomUUID();

    @Expose
    private UUID player;

    @Expose
    private UUID executor;

    @Expose
    private PunishmentType type;

    @Expose
    private String reason;

    @Expose
    private long creationTime = System.currentTimeMillis();

    @Expose
    private List<ClientPunishmentModification> modifications = new ArrayList<>();

    @Expose
    private long duration;

    public ClientPunishment(UUID player, UUID executor, PunishmentType type, String reason, long duration) {
        this.player = player;
        this.executor = executor;
        this.type = type;
        this.reason = reason;
        this.duration = duration;
    }

    @Override
    public List<PunishmentModification> getModifications() {
        return Collections.unmodifiableList(modifications);
    }

    @Override
    public long getExpirationDate() {
        if (duration == -1L) {
            return -1L;
        } else {
            return creationTime + duration;
        }
    }

    @Override
    public boolean isValid() {
        return duration == -1L || System.currentTimeMillis() < getExpirationDate();
    }

    @Override
    public void addModification(PunishmentModification punishmentModification) {
        modifications.add((ClientPunishmentModification) punishmentModification);

        duration = punishmentModification.getNewDuration();
    }

    @Override
    public void removeModification(UUID modificationId) {
        modifications.removeIf(punishmentModification -> punishmentModification.getId().equals(modificationId));
    }

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        output.writeLong(id.getMostSignificantBits());
        output.writeLong(id.getLeastSignificantBits());

        output.writeLong(player.getMostSignificantBits());
        output.writeLong(player.getLeastSignificantBits());

        output.writeLong(executor.getMostSignificantBits());
        output.writeLong(executor.getLeastSignificantBits());

        output.writeInt(type.ordinal());
        ObjectDataHelper.writeString(output, reason);
        output.writeLong(creationTime);
        output.writeLong(duration);

        output.writeInt(modifications.size());
        for (ClientPunishmentModification modification : modifications) {
            modification.writeData(output);
        }
    }

    @Override
    public void readData(ObjectDataInput input) throws IOException {
        id = new UUID(input.readLong(), input.readLong());
        player = new UUID(input.readLong(), input.readLong());
        executor = new UUID(input.readLong(), input.readLong());

        type = PunishmentType.values()[input.readInt()];
        reason = ObjectDataHelper.readString(input);
        creationTime = input.readLong();
        duration = input.readLong();

        int modificationsSize = input.readInt();
        for (int i = 0; i < modificationsSize; i++) {
            ClientPunishmentModification modification = new ClientPunishmentModification();
            modification.readData(input);
            modifications.add(modification);
        }
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof ClientPunishment punishment)) {
            return false;
        }

        return punishment.getId().equals(id);
    }
}
