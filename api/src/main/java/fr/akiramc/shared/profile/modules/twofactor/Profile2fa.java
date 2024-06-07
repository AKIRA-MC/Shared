package fr.akiramc.shared.profile.modules.twofactor;

public interface Profile2fa {
    /**
     * @return The allowed ip of the player
     */
    String getAllowedIp();

    /**
     * @param allowedIp The allowed ip to set
     */
    void setAllowedIp(String allowedIp);

    /**
     * @return If the player has 2fa enabled
     */
    boolean isEnabled();

    /**
     * @param enabled If the player will have 2fa enabled
     */
    void setEnabled(boolean enabled);

    /**
     * @return The secret key of the two factor authentication
     */
    String getSecretKey();

    /**
     * @param secretKey The secret key to set
     */
    void setSecretKey(String secretKey);
}
