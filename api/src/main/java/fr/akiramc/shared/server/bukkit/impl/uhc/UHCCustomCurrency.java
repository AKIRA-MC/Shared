package fr.akiramc.shared.server.bukkit.impl.uhc;

import fr.akiramc.shared.profile.Profile;

public interface UHCCustomCurrency {
    String hasEnoughCredit(Profile profile);

    void removeCredit(Profile profile);
}
