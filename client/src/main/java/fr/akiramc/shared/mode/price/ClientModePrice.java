package fr.akiramc.shared.mode.price;

import fr.akiramc.shared.mode.Mode;
import fr.akiramc.shared.profile.Profile;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ClientModePrice implements ModePrice {
    private boolean enable = false;
    private int price = 0;
    private String type = ClientPriceType.NONE.getName();

    @Override
    public PriceType getType() {
        return ClientPriceType.fromName(type);
    }

    @Override
    public void setType(String type) {
        this.type = type;
    }

    @Override
    public String hasEnoughCredit(Profile profile, Mode mode) {
        return getType().hasEnoughCredit(profile, mode);
    }

    @Override
    public void removeCredit(Profile profile, Mode mode) {
        getType().removeCredit(profile, mode);
    }
}
