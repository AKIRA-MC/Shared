package fr.akiramc.shared.profile.modules.coins;

public interface ProfileCoins {
    /**
     * @return The coins of the profile
     */
    int getCoins();

    /**
     * @param coins The coins to set
     */
    void setCoins(int coins);

    /**
     * @param coins      The coins to add
     * @param multiplier If the coins should be multiplied
     *                   The multiplier will most likely be used if there is a booster active
     *                   or a special event
     */
    void addCoins(int coins, boolean multiplier);

    /**
     * @return The multiplier of the profile
     */
    int getMultiplier();

    /**
     * @param multiplier The multiplier to set
     */
    void setMultiplier(int multiplier);
}
