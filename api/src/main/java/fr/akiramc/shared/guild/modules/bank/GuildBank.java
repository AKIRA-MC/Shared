package fr.akiramc.shared.guild.modules.bank;

public interface GuildBank {
    int getUpgrade();

    void setUpgrade(int upgrade);

    int getMaxCoins();

    int getCoins();

    void setCoins(int coins);
}
