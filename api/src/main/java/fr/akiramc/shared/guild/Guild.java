package fr.akiramc.shared.guild;

import fr.akiramc.shared.guild.modules.banner.GuildBanner;
import fr.akiramc.shared.guild.modules.data.GuildData;
import fr.akiramc.shared.guild.modules.member.GuildMember;
import fr.akiramc.shared.guild.modules.member.prestige.PrestigeType;

import java.util.Collection;
import java.util.UUID;

public interface Guild {
    /**
     * @return The unique id of the guild
     */
    UUID getId();

    /**
     * @return The name of the guild
     */
    String getName();

    /**
     * @param name The name of the guild
     */
    void setName(String name);

    /**
     * The tag of the guild is displayed in chat and in the guild member list
     *
     * @return The tag of the guild
     */
    String getTag();

    /**
     * @param tag The tag of the guild
     */
    void setTag(String tag);

    /**
     * @return The creation date of the guild
     */
    long getCreationDate();

    /**
     * @return The banner of the guild
     */
    GuildBanner getBanner();

    /**
     * @return The data of the guild
     */
    GuildData getData();

    /**
     * @return The members of the guild
     */
    Collection<GuildMember> getMembers();

    /**
     * @param uniqueId The unique id of the member
     * @return The member
     */
    GuildMember getMember(UUID uniqueId);

    /**
     * @param uniqueId The unique id of the member
     */
    void addMember(UUID uniqueId);

    /**
     * @param uniqueId The unique id of the member
     */
    void removeMember(UUID uniqueId);

    /**
     * @return The leader of the guild
     */
    GuildMember getLeader();

    /**
     * @return The prestige level of the guild
     */
    PrestigeType getPrestigeType();

    /**
     * @return The players that have been invited to join this guild
     */
    Collection<UUID> getInvites();

    /**
     * @param uniqueId The unique id of the player to invite
     */
    void addInvite(UUID uniqueId);

    /**
     * @param uniqueId The unique id of the player to remove from the invites
     */
    void removeInvite(UUID uniqueId);

    /**
     * @return The officers of the guild
     */
    Collection<GuildMember> getOfficers();
}
