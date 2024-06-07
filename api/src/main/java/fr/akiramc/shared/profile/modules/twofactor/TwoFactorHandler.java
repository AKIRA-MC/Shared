package fr.akiramc.shared.profile.modules.twofactor;

import fr.akiramc.shared.util.totp.GoogleAuthenticatorKey;

import java.util.UUID;

public interface TwoFactorHandler {
    /**
     * @param playerId The player to setup
     * @return The key to setup
     */
    GoogleAuthenticatorKey setup(UUID playerId);

    /**
     * @param ip     The ip of the player
     * @param player The player to authenticate
     * @param input  The input of the player
     * @return If the player is authenticated
     */
    boolean tryAuthentication(String ip, UUID player, int input);

    /**
     * @param playerId The player to check
     * @return If the player can setup 2fa
     */
    boolean canSetup(UUID playerId);

    /**
     * @param key  The key to check
     * @param code The code to check
     * @return If the code is correct
     */
    boolean checkCode(String key, int code);

    /**
     * @param playerId The player to check
     * @return If the player can authenticate
     */
    boolean canAuthenticate(UUID playerId);

    /**
     * @param playerId The player to check
     * @param address  The address to check
     * @return If the player is authenticated
     */
    boolean isAuthenticated(UUID playerId, String address);
}
