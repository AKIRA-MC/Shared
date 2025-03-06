package fr.akiramc.shared.twofactor;

import fr.akiramc.shared.ClientAPI;
import fr.akiramc.shared.profile.Profile;
import fr.akiramc.shared.profile.modules.twofactor.TwoFactorHandler;
import fr.akiramc.shared.util.HashUtils;
import fr.akiramc.shared.util.totp.GoogleAuthenticator;
import fr.akiramc.shared.util.totp.GoogleAuthenticatorKey;

import java.util.UUID;

public class ClientTwoFactorHandler implements TwoFactorHandler {
    private final GoogleAuthenticator authenticator = new GoogleAuthenticator();
    private final ClientAPI clientAPI;

    public ClientTwoFactorHandler(ClientAPI clientAPI) {
        this.clientAPI = clientAPI;
    }

    @Override
    public GoogleAuthenticatorKey setup(UUID playerId) {
        return authenticator.createCredentials();
    }

    @Override
    public boolean tryAuthentication(String ip, UUID uuid, int code) {
        if (code < 0) {
            return false;
        }

        Profile profile = clientAPI.getProfileHandler().getProfile(uuid);

        if (!checkCode(profile.getTwoFactor().getSecretKey(), code)) {
            return false;
        }

        profile.getTwoFactor().setAllowedIp(HashUtils.hash(ip));
        clientAPI.getProfileHandler().saveProfile(profile);
        return true;
    }

    @Override
    public boolean checkCode(String key, int code) {
        GoogleAuthenticator googleAuthenticator = new GoogleAuthenticator();
        return googleAuthenticator.authorize(key, code);
    }

    @Override
    public boolean canSetup(UUID playerId) {
        Profile profile = clientAPI.getProfileHandler().getProfile(playerId);

        if (profile.getTwoFactor().isEnabled()) {
            return false;
        }

        return profile.getTwoFactor().getSecretKey().isEmpty();
    }

    @Override
    public boolean canAuthenticate(UUID playerId) {
        Profile profile = clientAPI.getProfileHandler().getProfile(playerId);

        if (!profile.getTwoFactor().isEnabled()) {
            return false;
        }

        return !profile.getTwoFactor().getSecretKey().equalsIgnoreCase("");
    }

    @Override
    public boolean isAuthenticated(UUID playerId, String address) {
        if (ClientAPI.DEV) {
            return true;
        }

        if (ClientAPI.BETA) {
            return true;
        }

        Profile profile = clientAPI.getProfileHandler().getProfile(playerId);
        if (profile == null) {
            return false;
        }

        if (profile.getTwoFactor().isEnabled()) {
            return profile.getTwoFactor().getAllowedIp().equals(HashUtils.hash(address));
        }

        return !profile.getRanks().isModerator();
    }
}
