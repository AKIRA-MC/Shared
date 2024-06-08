package fr.akiramc.shared.server.bukkit.impl.uhc;

import fr.akiramc.shared.profile.Profile;

/**
 * Represents a custom currency for UHC
 */
public interface UHCCustomCurrency {
    /**
     * Returns if the player has enough credit to perform an action
     * The return value should be null if the player has enough credit
     * Otherwise, it should return the reason why the player doesn't have enough credit
     *
     * @param profile The profile to check
     * @return The reason why the player doesn't have enough credit, or null if the player has enough credit
     */
    String hasEnoughCredit(Profile profile);

    /**
     * Removes the credit from the player
     *
     * @param profile The profile to remove the credit from
     */
    void removeCredit(Profile profile);
}
