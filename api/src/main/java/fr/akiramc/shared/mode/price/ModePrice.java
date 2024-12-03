package fr.akiramc.shared.mode.price;

import fr.akiramc.shared.mode.Mode;
import fr.akiramc.shared.profile.Profile;

public interface ModePrice {
    boolean isEnable();

    void setEnable(boolean enable);

    int getPrice();

    void setPrice(int price);

    PriceType getType();

    void setType(String type);

    String hasEnoughCredit(Profile profile, Mode mode);

    void removeCredit(Profile profile, Mode mode);
}
