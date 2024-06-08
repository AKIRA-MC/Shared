package fr.akiramc.shared.server.bukkit.impl.uhc;

import fr.akiramc.shared.server.bukkit.BukkitServerData;

import java.util.Collection;
import java.util.Map;
import java.util.UUID;

/**
 * Represents the data of a UHC server
 */
public interface UHCServerData extends BukkitServerData {
    /**
     * Returns the custom name of the server
     *
     * @return The custom name of the server
     */
    String getCustomName();

    /**
     * Returns the game mode of the server
     *
     * @return The game mode of the server
     */
    UHCGameMode getGameMode();

    /**
     * Returns the game state of the server
     *
     * @return The game state of the server
     */
    UHCStatus getStatus();

    /**
     * REturns the name of the servers host
     *
     * @return The name of the servers host
     */
    String getHostName();

    /**
     * Returns the unique identifier of the host
     *
     * @return The unique identifier of the host
     */
    UUID getHostUniqueId();

    /**
     * Returns if the spectators are allowed
     *
     * @return If the spectators are allowed
     */
    boolean isSpectator();

    /**
     * Returns the duration of the game
     *
     * @return The duration of the game
     */
    int getGameDuration();

    /**
     * Returns the time until the players versus player is enabled
     *
     * @return The time until the players versus player is enabled
     */
    int getTimeUntilPvP();

    /**
     * Returns the time until the border starts shrinking
     *
     * @return The time until the border starts shrinking
     */
    int getTimeUntilBorder();

    /**
     * Returns the size of the border
     *
     * @return The size of the border
     */
    int getBorderSize();

    /**
     * Returns if the server is currently whitelisted
     *
     * @return If the server is currently whitelisted
     */
    boolean isWhitelisted();

    /**
     * Returns if the server is a private server
     *
     * @return If the server is a private server
     */
    boolean isPrivateServer();

    /**
     * Returns an unmodifiable collection of players that are whitelisted (their names)
     *
     * @return An unmodifiable collection of players that are whitelisted (their names)
     */
    Collection<String> getWhitelist();

    /**
     * Returns an unmodifiable collection of scenarios (their names)
     *
     * @return An unmodifiable collection of scenarios (their names)
     */
    Collection<String> getScenarios();

    /**
     * Returns an unmodifiable collection of players unique identifiers that are in the game
     *
     * @return An unmodifiable collection of players unique identifiers that are in the game
     */
    Collection<UUID> getPlayers();

    /**
     * Returns an unmodifiable collection of players that are blacklisted from the server
     *
     * @return An unmodifiable collection of players that are blacklisted from the server
     */
    Map<UUID, UHCBlacklist> getBlacklist();

    /**
     * Returns if the player is whitelisted
     *
     * @param name The name of the player
     * @return If the player is whitelisted
     */
    boolean isWhitelisted(String name);
}
