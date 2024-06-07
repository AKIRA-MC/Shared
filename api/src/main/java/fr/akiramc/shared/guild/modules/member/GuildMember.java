package fr.akiramc.shared.guild.modules.member;

import fr.akiramc.shared.guild.modules.member.prestige.GuildPrestige;

import java.util.UUID;

public interface GuildMember {
    /**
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
     * @param tag The tag of the member
     */
    void setTag(String tag);

    /**
     * @return The role of the member
     */
    GuildRole getRole();

    /**
     * @param role The role of the member
     */
    void setRole(GuildRole role);

    /**
     * @return The join time of the member
     */
    long getJoinTime();

    /**
     * @return The last online time of the member
     */
    GuildPrestige getPrestige();
}
