package fr.akiramc.shared.guild.modules.data;

public interface GuildData {
    /**
     * @return the level of the guild
     */
    int getLevel();

    /**
     * @param level the level of the guild
     */
    void setLevel(int level);

    /**
     * @param level the level to add
     */
    void addLevel(int level);

    /**
     * @param level the level to remove
     */
    void removeLevel(int level);

    /**
     * @return the experience of the guild
     */
    int getExperience();

    /**
     * @param experience the experience of the guild
     */
    void setExperience(int experience);

    /**
     * @param experience the experience to add
     */
    void addExperience(int experience);

    /**
     * @param experience the experience to remove
     */
    void removeExperience(int experience);

    /**
     * @return the experience needed to level up
     */
    int getExperienceNeeded();
}
