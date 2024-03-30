package fr.akiramc.shared.guild.modules.data;

public interface GuildData {
    int getLevel();

    void setLevel(int level);

    void addLevel(int level);

    void removeLevel(int level);

    int getExperience();

    void setExperience(int experience);

    void addExperience(int experience);

    void removeExperience(int experience);

    int getExperienceNeeded();
}
