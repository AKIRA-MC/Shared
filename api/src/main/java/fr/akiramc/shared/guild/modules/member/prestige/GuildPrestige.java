package fr.akiramc.shared.guild.modules.member.prestige;

/**
 * This class represents the prestige of a guild. The prestige of a guild is the level and the experience of the guild.
 */
public interface GuildPrestige {
    /**
     * Returns the prestige level of the guild
     *
     * @return The prestige level of the guild
     */
    int getPrestigeExperience();

    /**
     * Sets the prestige level of the guild
     *
     * @param prestigeExperience The prestige level of the guild
     */
    void setPrestigeExperience(int prestigeExperience);

    /**
     * Adds a prestige level to the guild
     *
     * @param prestigeExperience The prestige level to add
     */
    void addPrestigeExperience(int prestigeExperience);

    /**
     * Removes a prestige level from the guild
     *
     * @param prestigeExperience The prestige level to remove
     */
    void removePrestigeExperience(int prestigeExperience);

    /**
     * Returns the prestige type of the guild
     *
     * @return The prestige type of the guild
     */
    PrestigeType getPrestigeType();
}
