package fr.akiramc.shared.mode.price;

import fr.akiramc.shared.mode.Mode;
import fr.akiramc.shared.profile.Profile;

public interface PriceType {
    String getName();

    String hasEnoughCredit(Profile profile, Mode mode);

    void removeCredit(Profile profile, Mode mode);
}
