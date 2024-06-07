package fr.akiramc.shared.connection;

public interface ConnectionResult {
    /**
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
     * @return The country of the IP address
     */
    String getCountry();

    /**
     * @return The ASN of the IP address
     */
    int getAsn();

    /**
     * @return The organization of the IP address
     */
    String getOrg();
}
