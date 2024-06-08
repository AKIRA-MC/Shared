package fr.akiramc.shared.profile.modules.twofactor;

/**
 * Interface for the two factor authentication profile
 */
public interface Profile2fa {
    /**
     * Returns the allowed ip of the player
     *
     * @return The allowed ip of the player
     */
    String getAllowedIp();

    /**
     * Sets the allowed ip of the player
     *
     * @param allowedIp The allowed ip to set
     */
    void setAllowedIp(String allowedIp);

    /**
     * Returns if the player has 2fa enabled
     *
     * @return If the player has 2fa enabled
     */
    boolean isEnabled();

    /**
     * Sets if the player will have 2fa enabled
     *
     * @param enabled If the player will have 2fa enabled
     */
    void setEnabled(boolean enabled);

    /**
     * Returns the secret key of the two factor authentication
     *
     * @return The secret key of the two factor authentication
     */
    String getSecretKey();

    /**
     * Sets the secret key of the two factor authentication
     *
     * @param secretKey The secret key to set
     */
    void setSecretKey(String secretKey);
}
