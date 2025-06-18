package fr.akiramc.shared.profile.modules.level;

import fr.akiramc.shared.util.chat.SharedColor;

import java.util.UUID;

public interface ProfileLevel {
    int getLevel();

    void setLevel(int level);

    int getExperience();

    void setExperience(int experience);

    void addExperience(int experience);

    int getExperienceNeeded();

    void setExperienceNeeded(int experienceToNextLevel);

    int getExperienceNeeded(int level);

    int getMaxLevel(int prestigeLevel);

    int getMaxLevel();

    int getPrestigeLevel();

    void setPrestigeLevel(int prestigeLevel);

    PrestigeType getPrestigeType();

    void setPrestigeType(PrestigeType prestigeType);

    SharedColor getPrestigeColor();

    void setPrestigeColor(SharedColor prestigeColor);
}
