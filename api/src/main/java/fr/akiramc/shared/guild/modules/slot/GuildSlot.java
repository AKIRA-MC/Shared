package fr.akiramc.shared.guild.modules.slot;

public interface GuildSlot {
    int getUpgrade();

    void setUpgrade(int upgrade);

    int getSlot();

    int getPointsToNextSlot();

    int getStarsToNextSlot();
}
