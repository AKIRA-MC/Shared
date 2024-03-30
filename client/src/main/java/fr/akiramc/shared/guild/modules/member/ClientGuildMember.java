package fr.akiramc.shared.guild.modules.member;

import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import fr.akiramc.shared.guild.modules.member.prestige.ClientGuildPrestige;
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
    private UUID uniqueId;
    private String tag;
    private GuildRole role;
    private long joinTime;

    private ClientGuildPrestige prestige = new ClientGuildPrestige();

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

        prestige.writeData(output);
    }

    @Override
    public void readData(ObjectDataInput input) throws IOException {
        uniqueId = new UUID(input.readLong(), input.readLong());

        tag = ObjectDataHelper.readString(input);

        role = GuildRole.values()[input.readInt()];
        joinTime = input.readLong();

        prestige.readData(input);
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
