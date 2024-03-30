package fr.akiramc.shared.guild.modules.member.prestige;

public interface GuildPrestige {
    int getPrestigeExperience();

    void setPrestigeExperience(int prestigeExperience);

    void addPrestigeExperience(int prestigeExperience);

    void removePrestigeExperience(int prestigeExperience);

    PrestigeType getPrestigeType();
}
