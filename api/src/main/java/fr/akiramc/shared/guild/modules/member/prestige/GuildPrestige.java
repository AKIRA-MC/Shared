package fr.akiramc.shared.guild.modules.member.prestige;

public interface GuildPrestige {
    /**
     * @return The prestige level of the guild
     */
    int getPrestigeExperience();

    /**
     * @param prestigeExperience The prestige level of the guild
     */
    void setPrestigeExperience(int prestigeExperience);

    /**
     * @param prestigeExperience The prestige level to add
     */
    void addPrestigeExperience(int prestigeExperience);

    /**
     * @param prestigeExperience The prestige level to remove
     */
    void removePrestigeExperience(int prestigeExperience);

    /**
     * @return The prestige type of the guild
     */
    PrestigeType getPrestigeType();
}
