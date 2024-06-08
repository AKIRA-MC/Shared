package fr.akiramc.shared.guild.modules.data;

/**
 * This class represents the data of a guild. The data of a guild is the level and the experience of the guild.
 */
public interface GuildData {
    /**
     * Returns the level of the guild
     *
     * @return the level of the guild
     */
    int getLevel();

    /**
     * Sets the level of the guild
     *
     * @param level the level of the guild
     */
    void setLevel(int level);

    /**
     * Adds a level to the guild
     *
     * @param level the level to add
     */
    void addLevel(int level);

    /**
     * Removes a level from the guild
     *
     * @param level the level to remove
     */
    void removeLevel(int level);

    /**
     * Returns the experience of the guild
     *
     * @return the experience of the guild
     */
    int getExperience();

    /**
     * Sets the experience of the guild
     *
     * @param experience the experience of the guild
     */
    void setExperience(int experience);

    /**
     * Adds experience to the guild
     *
     * @param experience the experience to add
     */
    void addExperience(int experience);

    /**
     * Removes experience from the guild
     *
     * @param experience the experience to remove
     */
    void removeExperience(int experience);

    /**
     * Returns the experience needed to level up
     *
     * @return the experience needed to level up
     */
    int getExperienceNeeded();
}
