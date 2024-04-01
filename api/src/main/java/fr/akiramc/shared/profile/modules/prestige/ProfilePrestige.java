package fr.akiramc.shared.profile.modules.prestige;

public interface ProfilePrestige {
    int getLevel();

    void setLevel(int level);

    int getExperience();

    void setExperience(int experience);

    void addExperience(int experience, boolean multiplier);

    int getExperienceNeeded();

    int getMultiplier();

    void setMultiplier(int multiplier);
}
