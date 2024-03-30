package fr.akiramc.shared.guild;

import fr.akiramc.shared.guild.modules.banner.GuildBanner;
import fr.akiramc.shared.guild.modules.data.GuildData;
import fr.akiramc.shared.guild.modules.member.GuildMember;
import fr.akiramc.shared.guild.modules.member.prestige.PrestigeType;

import java.util.Collection;
import java.util.UUID;

public interface Guild {
    UUID getId();

    String getName();

    void setName(String name);

    String getTag();

    void setTag(String tag);

    long getCreationDate();

    GuildBanner getBanner();

    GuildData getData();

    Collection<GuildMember> getMembers();

    GuildMember getMember(UUID uniqueId);

    void addMember(UUID uniqueId);

    void removeMember(UUID uniqueId);

    GuildMember getLeader();

    PrestigeType getPrestigeType();

    Collection<UUID> getInvites();

    void addInvite(UUID uniqueId);

    void removeInvite(UUID uniqueId);

    Collection<GuildMember> getOfficers();
}
