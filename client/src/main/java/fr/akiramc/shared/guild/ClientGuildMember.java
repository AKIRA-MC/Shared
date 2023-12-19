package fr.akiramc.shared.guild;

import com.google.gson.annotations.Expose;
import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import fr.akiramc.shared.util.ObjectDataHelper;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.IOException;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ClientGuildMember implements GuildMember, DataSerializable {
    @Expose
    private UUID uniqueId;

    @Expose
    private String tag;

    @Expose
    private GuildRole role;

    @Expose
    private long joinTime;

    public ClientGuildMember(UUID uniqueId) {
        this.uniqueId = uniqueId;
        this.tag = "";
        this.role = GuildRole.MEMBER;
        this.joinTime = System.currentTimeMillis();
    }

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        output.writeLong(uniqueId.getMostSignificantBits());
        output.writeLong(uniqueId.getLeastSignificantBits());
        ObjectDataHelper.writeString(output, tag);
        output.writeInt(role.ordinal());
        output.writeLong(joinTime);
    }

    @Override
    public void readData(ObjectDataInput input) throws IOException {
        uniqueId = new UUID(input.readLong(), input.readLong());
        tag = ObjectDataHelper.readString(input);
        role = GuildRole.values()[input.readInt()];
        joinTime = input.readLong();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        ClientGuildMember that = (ClientGuildMember) o;

        return uniqueId.equals(that.uniqueId);
    }

    @Override
    public int hashCode() {
        return uniqueId.hashCode();
    }
}
