package fr.akiramc.shared.profile.modules.prestige;

/**
 * Contains the prestige of the player
 */
public interface ProfilePrestige {
    /**
     * Returns the level of the player
     *
     * @return The level of the player
     */
    int getLevel();

    /**
     * Sets the level of the player
     *
     * @param level The level to set
     */
    void setLevel(int level);

    /**
     * Return the experience of the player
     *
     * @return The experience of the player
     */
    int getExperience();

    /**
     * Sets the experience of the player
     *
     * @param experience The experience to set
     */
    void setExperience(int experience);

    /**
     * Adds experience to the player
     *
     * @param experience The experience to add
     * @param multiplier If the experience should be multiplied
     */
    void addExperience(int experience, boolean multiplier);

    /**
     * Returns the experience needed to level up
     *
     * @return The experience needed to level up
     */
    int getExperienceNeeded();

    /**
     * Returns the multiplier of the profile
     *
     * @return The multiplier of the profile
     */
    int getMultiplier();

    /**
     * Sets the multiplier of the profile
     *
     * @param multiplier The multiplier to set
     */
    void setMultiplier(int multiplier);
}
