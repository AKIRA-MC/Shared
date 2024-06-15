package fr.akiramc.shared.guild;

import fr.akiramc.shared.guild.modules.banner.GuildBanner;
import fr.akiramc.shared.guild.modules.member.GuildMember;

import java.util.Collection;
import java.util.UUID;

/**
 * This class represents a guild. A guild is a private group of players. Each guild has a leader, officers, and members.
 */
public interface Guild {
    /**
     * The unique id of the guild is used to identify the guild
     *
     * @return The unique id of the guild
     */
    UUID getId();

    /**
     * The name of the guild is displayed in chat and in the guild member list
     *
     * @return The name of the guild
     */
    String getName();

    /**
     * The name of the guild is displayed in chat and in the guild member list
     *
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
     * The tag of the guild is displayed in chat and in the guild member list
     *
     * @param tag The tag of the guild
     */
    void setTag(String tag);

    /**
     * The creation date of the guild is the date when the guild was created
     *
     * @return The creation date of the guild
     */
    long getCreationDate();

    /**
     * The slot of the guild
     *
     * @return The slot of the guild
     */
    int getSlots();

    /**
     * The slot of the guild
     *
     * @param slots The slot of the guild
     */
    void setSlots(int slots);
    /**
     *
     * The level of the guild
     *
     * @return The level of the guild
     */
    int getLevel();

    /**
     * The level of the guild is used to determine the experience needed to level up
     *
     * @param level The level of the guild
     */
    void setLevel(int level);

    /**
     * The experience of the guild
     *
     * @return The experience of the guild
     */
    int getExperience();

    /**
     * The experience of the guild
     *
     * @param experience The experience of the guild
     */
    void setExperience(int experience);

    /**
     * The experience needed to level up the guild
     *
     * @return The experience needed to level up the guild
     */
    int getExperienceNeeded();

    /**
     * The experience needed to level up the guild
     *
     * @param experienceNeeded The experience needed to level up the guild
     */
    void setExperienceNeeded(int experienceNeeded);

    /**
     * This method calculates the experience needed to level up the guild
     *
     * @param level The level of the guild
     * @return The experience needed to level up the guild
     */
    int calculateExperienceNeeded(int level);

    /**
     * The banner of the guild is displayed in the guild member list
     *
     * @return The banner of the guild
     */
    GuildBanner getBanner();

    /**
     * The members of the guild are the players that are in the guild
     *
     * @return The members of the guild
     */
    Collection<GuildMember> getMembers();

    /**
     * Retrieves a member from the guild by their unique id
     *
     * @param uniqueId The unique id of the member
     * @return The member
     */
    GuildMember getMember(UUID uniqueId);

    /**
     * Adds a member to the guild
     *
     * @param uniqueId The unique id of the member
     */
    void addMember(UUID uniqueId);

    /**
     * Removes a member from the guild
     *
     * @param uniqueId The unique id of the member
     */
    void removeMember(UUID uniqueId);

    /**
     * The leader of the guild is the player that created the guild
     *
     * @return The leader of the guild
     */
    GuildMember getLeader();

    /**
     * Returns all the players that have been invited to join this guild
     * The returned value is an unmodifiable collection, use {@link #addInvite(UUID)} and
     * {@link #removeInvite(UUID)} to modify the invites
     *
     * @return The players that have been invited to join this guild
     */
    Collection<UUID> getInvites();

    /**
     * Adds a player to the invites
     *
     * @param uniqueId The unique id of the player to invite
     */
    void addInvite(UUID uniqueId);

    /**
     * Removes a player from the invites
     *
     * @param uniqueId The unique id of the player to remove from the invites
     */
    void removeInvite(UUID uniqueId);

    /**
     * The officers of the guild are the players that have been promoted by the leader
     *
     * @return The officers of the guild
     */
    Collection<GuildMember> getOfficers();
}
