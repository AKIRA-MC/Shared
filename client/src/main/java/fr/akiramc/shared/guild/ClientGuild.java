package fr.akiramc.shared.guild;

import com.google.gson.annotations.SerializedName;
import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import fr.akiramc.shared.guild.modules.bank.ClientGuildBank;
import fr.akiramc.shared.guild.modules.banner.ClientGuildBanner;
import fr.akiramc.shared.guild.modules.upgrade.ClientGuildUpgrade;
import fr.akiramc.shared.util.ObjectDataHelper;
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
    @SerializedName("_id")
    private UUID id;
    private String name;

    private ClientGuildBanner banner = new ClientGuildBanner();
    private ClientGuildBank bank = new ClientGuildBank();
    private ClientGuildUpgrade upgrade = new ClientGuildUpgrade();

    private String tag;
    private int slot;
    private List<ClientGuildMember> members;
    private List<UUID> invites;
    private long creationDate;

    public ClientGuild(UUID holder, String name, String tag) {
        this.id = UUID.randomUUID();
        this.name = name;
        this.tag = tag;
        this.members = new ArrayList<>();
        this.invites = new ArrayList<>();
        this.creationDate = System.currentTimeMillis();

        ClientGuildMember member = new ClientGuildMember(holder);
        member.setRole(GuildRole.LEADER);
        this.members.add(member);
    }

    @Override
    public Collection<GuildMember> getMembers() {
        return Collections.unmodifiableCollection(this.members);
    }

    @Override
    public Collection<GuildMember> getOfficers() {
        List<GuildMember> officers = new ArrayList<>();

        for (GuildMember member : this.members) {
            if (member.getRole() == GuildRole.OFFICER) {
                officers.add(member);
            }
        }

        return officers;
    }

    @Override
    public GuildMember getMember(UUID uniqueId) {
        for (GuildMember member : this.members) {
            if (member.getUniqueId().equals(uniqueId)) {
                return member;
            }
        }

        return null;
    }

    @Override
    public Collection<UUID> getInvites() {
        return Collections.unmodifiableCollection(invites);
    }

    @Override
    public void addInvite(UUID uniqueId) {
        this.invites.add(uniqueId);
    }

    @Override
    public void removeInvite(UUID uniqueId) {
        this.invites.remove(uniqueId);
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

    @Override
    public GuildMember getLeader() {
        for (GuildMember member : this.members) {
            if (member.getRole() == GuildRole.LEADER) {
                return member;
            }
        }

        return null;
    }

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        output.writeLong(id.getMostSignificantBits());
        output.writeLong(id.getLeastSignificantBits());
        ObjectDataHelper.writeString(output, name);
        ObjectDataHelper.writeString(output, tag);

        banner.writeData(output);
        bank.writeData(output);
        upgrade.writeData(output);

        output.writeLong(creationDate);

        output.writeInt(members.size());
        for (ClientGuildMember member : members) {
            member.writeData(output);
        }

        output.writeInt(invites.size());
        for (UUID invite : invites) {
            output.writeLong(invite.getMostSignificantBits());
            output.writeLong(invite.getLeastSignificantBits());
        }
    }

    @Override
    public void readData(ObjectDataInput input) throws IOException {
        id = new UUID(input.readLong(), input.readLong());
        name = ObjectDataHelper.readString(input);
        tag = ObjectDataHelper.readString(input);

        banner.readData(input);
        bank.readData(input);
        upgrade.readData(input);

        creationDate = input.readLong();

        members = new ArrayList<>();
        int size = input.readInt();
        for (int i = 0; i < size; i++) {
            ClientGuildMember member = new ClientGuildMember();
            member.readData(input);

            members.add(member);
        }

        invites = new ArrayList<>();
        size = input.readInt();
        for (int i = 0; i < size; i++) {
            invites.add(new UUID(input.readLong(), input.readLong()));
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        ClientGuild that = (ClientGuild) o;

        return id.equals(that.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}
