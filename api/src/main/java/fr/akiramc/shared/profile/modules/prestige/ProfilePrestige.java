package fr.akiramc.shared.profile.modules.prestige;

public interface ProfilePrestige {
    /**
     * @return The level of the player
     */
    int getLevel();

    /**
     * @param level The level to set
     */
    void setLevel(int level);

    /**
     * @return The experience of the player
     */
    int getExperience();

    /**
     * @param experience The experience to set
     */
    void setExperience(int experience);

    /**
     * @param experience The experience to add
     * @param multiplier If the experience should be multiplied
     */
    void addExperience(int experience, boolean multiplier);

    /**
     * @return The experience needed to level up
     */
    int getExperienceNeeded();

    /**
     * @return The multiplier of the profile
     */
    int getMultiplier();

    /**
     * @param multiplier The multiplier to set
     */
    void setMultiplier(int multiplier);
}
