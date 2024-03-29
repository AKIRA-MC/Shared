package fr.akiramc.shared.guild.modules.upgrade;

public interface GuildUpgrade {
    int getLevel();

    void setLevel(int level);

    int getStars();

    void setStars(int stars);

    int getStarsToNextLevel();

    int getPoints();

    void setPoints(int points);

    int getPointsToNextLevel();
}
