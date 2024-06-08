package fr.akiramc.shared.connection;

/**
 * Represents the type of the IP address
 */
public enum AddressType {
    /**
     * Normal IP address
     * <p>
     * This is a normal IP address that is likely not a VPN or proxy.
     */
    NORMAL("Normal"),
    /**
     * Data Center IP address
     * <p>
     * This is an IP address that is likely a data center. Most VPNs and proxies are hosted on data centers.
     */
    DATA_CENTER("Data Center"),
    /**
     * Public Proxy IP address
     * <p>
     * This is an IP address that is likely a public proxy. Public proxies are often used to hide the user's real IP address.
     */
    PUBLIC_PROXY("Public Proxy"),
    /**
     * Tor Exit Relay IP address
     * <p>
     * This is an IP address that is likely a Tor exit relay. Tor exit relays are used to connect to the Tor network.
     */
    TOR_RELAY("Tor Exit Relay");

    public final String displayName;

    /**
     * @param displayName The display name of the address type
     */
    AddressType(String displayName) {
        this.displayName = displayName;
    }

    /**
     * Returns the display name of the address type
     *
     * @return The display name of the address type
     */
    public String getDisplayName() {
        return displayName;
    }

    /**
     * The main purpose of the {@link ConnectionHandler} is to prevent non-normal IP addresses from connecting to the server.
     * This is done by checking the IP address of the player and determining if it is a VPN, proxy, or Tor exit relay.
     *
     * @return If the address type is not normal
     */
    public boolean is() {
        return this != NORMAL;
    }
}
