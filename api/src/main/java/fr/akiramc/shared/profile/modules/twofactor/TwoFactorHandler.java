package fr.akiramc.shared.profile.modules.twofactor;

import java.util.UUID;

public interface TwoFactorHandler {

    void setup(UUID player);

    boolean authenticate(UUID player, int input);

    boolean canSetup(UUID player);

    boolean canAuthenticate(UUID player);

}
