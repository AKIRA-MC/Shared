package fr.akiramc.shared.profile.modules.coins;

/**
 * Represents the coins of a profile
 */
public interface ProfileCoins {
    /**
     * Returns the coins of the profile
     *
     * @return The coins of the profile
     */
    int getCoins();

    /**
     * Sets the coins of the profile
     *
     * @param coins The coins to set
     */
    void setCoins(int coins);

    /**
     * Adds coins to the profile
     *
     * @param coins      The coins to add
     * @param multiplier If the coins should be multiplied
     *                   The multiplier will most likely be used if there is a booster active
     *                   or a special event
     */
    void addCoins(int coins, boolean multiplier);

    /**
     * Returns the multiplier of the profile
     *
     * @return The multiplier of the profile
     */
    int getMultiplier();

    /**
     * Sets the multiplier of the profile
     *
     * @param multiplier The multiplier to set
     */
    void setMultiplier(int multiplier);
}
