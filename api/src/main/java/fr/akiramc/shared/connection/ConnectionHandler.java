package fr.akiramc.shared.connection;

import fr.akiramc.shared.API;

import java.util.UUID;
import java.util.function.Consumer;

/**
 * This class is used to manage the connection between the server and the clients. It is mainly used
 * to check if the player's IP address is a VPN, proxy, or Tor exit relay.
 *
 * @see API#getConnectionHandler()
 */
public interface ConnectionHandler {
    /**
     * Check if the player's IP address is a VPN, proxy, or Tor exit relay.
     * <p>
     * This method will return the result asynchronously.
     *
     * @param player   The player's UUID
     * @param ip       The player's IP address
     * @param consumer The consumer to accept the result
     */
    void checkIp(UUID player, String ip, Consumer<ConnectionResult> consumer);

    /**
     * Check if the IP address is whitelisted.
     * <p>
     * If the IP address is whitelisted the player will bypass the VPN check.
     *
     * @param ip The IP address to check
     * @return If the IP address is whitelisted
     */
    boolean isWhitelisted(String ip);

    /**
     * Check if the player is whitelisted.
     * This method will most likely execute slower than {@link #isWhitelisted(String)} as
     * it gets the player's IP address to execute the check.
     *
     * @param player The player's UUID
     * @return If the player is whitelisted
     * @see #isWhitelisted(String)
     */
    boolean isWhitelistedPlayer(UUID player);

    /**
     * Add an IP address to the whitelist.
     *
     * @param ip The IP address to whitelist
     */
    void addWhitelist(String ip);

    /**
     * Remove an IP address from the whitelist.
     *
     * @param ip The IP address to remove from the whitelist
     */
    void removeWhitelist(String ip);

    /**
     * Add a player to the whitelist.
     *
     * @param player The player's UUID to whitelist
     * @see #addWhitelist(String)
     */
    void addWhitelistPlayer(UUID player);

    /**
     * Remove a player from the whitelist.
     *
     * @param player The player's UUID to remove from the whitelist
     * @see #removeWhitelist(String)
     */
    void removeWhitelistPlayer(UUID player);
}
