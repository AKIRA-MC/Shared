package fr.akiramc.shared.guild;

import fr.akiramc.shared.guild.banner.GuildBanner;

import java.util.Collection;
import java.util.UUID;

public interface Guild {
    UUID getId();

    String getName();

    void setName(String name);

    String getTag();

    void setTag(String tag);

    int getExperience();

    void setExperience(int experience);

    long getCreationDate();

    GuildBanner getBanner();

    Collection<GuildMember> getMembers();

    GuildMember getMember(UUID uniqueId);

    void addMember(UUID uniqueId);

    void removeMember(UUID uniqueId);

    void setRole(UUID uniqueId, GuildRole role);

    void setTag(UUID uniqueId, String tag);

    GuildMember getLeader();

    Collection<UUID> getInvites();

    void addInvite(UUID uniqueId);

    void removeInvite(UUID uniqueId);

    Collection<GuildMember> getOfficers();
}
