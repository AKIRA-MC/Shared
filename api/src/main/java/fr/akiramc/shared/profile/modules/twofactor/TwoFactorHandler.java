package fr.akiramc.shared.profile.modules.twofactor;

import fr.akiramc.shared.util.totp.GoogleAuthenticatorKey;

import java.util.UUID;

public interface TwoFactorHandler {
    GoogleAuthenticatorKey setup(UUID playerId);

    boolean tryAuthentification(String ip, UUID player, int input);

    boolean canSetup(UUID playerId);

    boolean checkCode(String key, int code);

    boolean canAuthenticate(UUID playerId);

    boolean isAuthenticated(UUID playerId, String address);
}
