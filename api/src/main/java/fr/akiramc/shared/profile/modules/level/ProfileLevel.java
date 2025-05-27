package fr.akiramc.shared.profile.modules.level;

public interface ProfileLevel {
    int getLevel();

    void setLevel(int level);

    int getExperience();

    void setExperience(int experience);

    int getExperienceNeeded();

    void setExperienceNeeded(int experienceToNextLevel);

    int updateExperienceNeeded(int level);

    int getPrestigeLevel();

    void setPrestigeLevel(int prestigeLevel);

    PrestigeType getPrestigeType();

    void setPrestigeType(PrestigeType prestigeType);

    int getMaxLevel();
}
