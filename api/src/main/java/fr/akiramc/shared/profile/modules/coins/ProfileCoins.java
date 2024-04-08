package fr.akiramc.shared.profile.modules.coins;

public interface ProfileCoins {
    int getCoins();

    void setCoins(int coins);

    void addCoins(int coins, boolean multiplier);

    int getMultiplier();

    void setMultiplier(int multiplier);
}
