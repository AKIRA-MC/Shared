package fr.rhodless.shared.profile.modules.ranks;

import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import fr.rhodless.shared.API;
import fr.rhodless.shared.profile.modules.rank.ProfileGrant;
import fr.rhodless.shared.rank.Rank;
import fr.rhodless.shared.util.ObjectDataHelper;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.util.UUID;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class ClientProfileGrant implements ProfileGrant, DataSerializable {
    private UUID id;
    private String rankId;
    private long duration;
    private long expiration;
    private long executedAt;
    private UUID issuer;
    private String reason;

    public ClientProfileGrant(String rankId, long duration, UUID issuer, String reason) {
        this.id = UUID.randomUUID();
        this.rankId = rankId;
        this.duration = duration;
        this.expiration = duration == -1 ? duration : System.currentTimeMillis() + duration;
        this.executedAt = System.currentTimeMillis();
        this.issuer = issuer;
        this.reason = reason;
    }

    @Override
    public boolean isActive() {
        return duration == -1 || System.currentTimeMillis() < expiration;
    }

    @Override
    public boolean isDefault() {
        return rankId.equals("joueur");
    }

    @Override
    public Rank getRank() {
        return API.getRankHandler().getRank(rankId);
    }

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        writeNormalData(output);
    }

    public void writeNormalData(DataOutput output) throws IOException {
        output.writeLong(id.getMostSignificantBits());
        output.writeLong(id.getLeastSignificantBits());

        ObjectDataHelper.writeString(output, rankId);
        output.writeLong(duration);
        output.writeLong(expiration);
        output.writeLong(executedAt);

        output.writeLong(issuer.getMostSignificantBits());
        output.writeLong(issuer.getLeastSignificantBits());

        ObjectDataHelper.writeString(output, reason);
    }

    @Override
    public void readData(ObjectDataInput input) throws IOException {
        readNormalData(input);
    }

    public void readNormalData(DataInput objectDataInput) throws IOException {
        id = new UUID(objectDataInput.readLong(), objectDataInput.readLong());

        rankId = ObjectDataHelper.readString(objectDataInput);
        duration = objectDataInput.readLong();
        expiration = objectDataInput.readLong();
        executedAt = objectDataInput.readLong();

        issuer = new UUID(objectDataInput.readLong(), objectDataInput.readLong());

        reason = ObjectDataHelper.readString(objectDataInput);
    }
}
