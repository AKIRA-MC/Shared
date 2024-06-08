package fr.akiramc.shared.guild.modules.member;

import fr.akiramc.shared.guild.modules.member.prestige.GuildPrestige;

import java.util.UUID;

/**
 * This class represents a guild member. A guild member is a member of a guild.
 */
public interface GuildMember {
    /**
     * Returns the unique id of the member
     *
     * @return The unique id of the member
     */
    UUID getUniqueId();

    /**
     * Returns the name of the member
     * <p>
     * The tag will be mostly used for display purposes on the guild member list
     *
     * @return The tag of the member
     */
    String getTag();

    /**
     * Sets the tag of the member
     *
     * @param tag The tag of the member
     */
    void setTag(String tag);

    /**
     * Returns the role of the member
     *
     * @return The role of the member
     */
    GuildRole getRole();

    /**
     * Sets the role of the member
     *
     * @param role The role of the member
     */
    void setRole(GuildRole role);

    /**
     * Returns the join time of the member
     *
     * @return The join time of the member
     */
    long getJoinTime();

    /**
     * Returns the last online time of the member
     *
     * @return The last online time of the member
     */
    GuildPrestige getPrestige();
}
