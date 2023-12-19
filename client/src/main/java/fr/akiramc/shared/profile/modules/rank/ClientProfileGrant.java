package fr.akiramc.shared.profile.modules.rank;

import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import fr.akiramc.shared.API;
import fr.akiramc.shared.rank.Rank;
import fr.akiramc.shared.util.ObjectDataHelper;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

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
        id = new UUID(input.readLong(), input.readLong());

        rankId = ObjectDataHelper.readString(input);
        duration = input.readLong();
        expiration = input.readLong();
        executedAt = input.readLong();

        issuer = new UUID(input.readLong(), input.readLong());

        reason = ObjectDataHelper.readString(input);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        ClientProfileGrant that = (ClientProfileGrant) o;

        return id.equals(that.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}
