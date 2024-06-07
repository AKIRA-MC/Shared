package fr.akiramc.shared.server.bukkit.impl.uhc;

import fr.akiramc.shared.profile.Profile;

public interface UHCCustomCurrency {
    /**
     * @param profile The profile to check
     * @return The reason why the player doesn't have enough credit, or null if the player has enough credit
     */
    String hasEnoughCredit(Profile profile);

    /**
     * @param profile The profile to remove the credit from
     */
    void removeCredit(Profile profile);
}
