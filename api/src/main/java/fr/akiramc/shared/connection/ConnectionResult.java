package fr.akiramc.shared.connection;

/**
 * Represents the result of the connection check
 */
public interface ConnectionResult {
    /**
     * Returns if the IP address is a VPN, proxy, or Tor exit relay
     *
     * @return If the IP address is a VPN, proxy, or Tor exit relay
     */
    boolean isVPN();

    /**
     * Returns the IP address
     * <p>
     * These IP addresses are not hashed and are the real IP addresses of the player.
     * However, the IP addresses does not contain any player information making it
     * impossible to identify the player.
     *
     * @return The IP address
     */
    String getIp();

    /**
     * Returns the country of the IP address
     *
     * @return The country of the IP address
     */
    String getCountry();

    /**
     * Returns the ASN of the IP address
     *
     * @return The ASN of the IP address
     */
    int getAsn();

    /**
     * Returns the organization of the IP address
     *
     * @return The organization of the IP address
     */
    String getOrg();
}
