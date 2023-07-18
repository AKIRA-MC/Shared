package fr.rhodless.shared.guild;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import fr.rhodless.shared.util.ObjectDataHelper;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.IOException;
import java.util.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ClientGuild implements Guild, DataSerializable {
    @Expose
    @SerializedName("_id")
    private UUID id;

    @Expose
    private String name;

    @Expose
    private String tag;

    @Expose
    private int experience;
    
    @Expose
    List<ClientGuildMember> members;

    public ClientGuild(String name, String tag) {
        this.id = UUID.randomUUID();
        this.name = name;
        this.tag = tag;
        this.experience = 0;
    }

    @Override
    public Collection<GuildMember> getMembers() {
        return Collections.unmodifiableCollection(this.members);
    }

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        output.writeLong(id.getMostSignificantBits());
        output.writeLong(id.getLeastSignificantBits());
        ObjectDataHelper.writeString(output, name);
        ObjectDataHelper.writeString(output, tag);
        output.writeInt(experience);

        output.writeInt(members.size());
        for (ClientGuildMember member : members) {
            member.writeData(output);
        }
    }

    @Override
    public void readData(ObjectDataInput input) throws IOException {
        id = new UUID(input.readLong(), input.readLong());
        name = ObjectDataHelper.readString(input);
        tag = ObjectDataHelper.readString(input);
        experience = input.readInt();

        members = new ArrayList<>();
        int size = input.readInt();
        for (int i = 0; i < size; i++) {
            ClientGuildMember member = new ClientGuildMember();
            member.readData(input);

            members.add(member);
        }
    }

    @Override
    public void addMember(UUID uniqueId) {
        this.members.add(new ClientGuildMember(uniqueId));
    }

    @Override
    public void removeMember(UUID uniqueId) {
        this.members.removeIf(member -> member.getUniqueId().equals(uniqueId));
    }

    @Override
    public void setRole(UUID uniqueId, GuildRole role) {
        for (ClientGuildMember m : this.members) {
            if (m.getUniqueId().equals(uniqueId)) {
                m.setRole(role);
                break;
            }
        }
    }

    @Override
    public void setTag(UUID uniqueId, String tag) {
        for (ClientGuildMember m : this.members) {
            if (m.getUniqueId().equals(uniqueId)) {
                m.setTag(tag);
                break;
            }
        }
    }
}
