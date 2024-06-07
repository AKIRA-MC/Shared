package fr.akiramc.shared.server.bukkit.impl.uhc;

import fr.akiramc.shared.server.bukkit.BukkitServerData;

import java.util.Collection;
import java.util.Map;
import java.util.UUID;

public interface UHCServerData extends BukkitServerData {
    /**
     * @return The custom name of the server
     */
    String getCustomName();

    /**
     * @return The game mode of the server
     */
    UHCGameMode getGameMode();

    /**
     * @return The game state of the server
     */
    UHCStatus getStatus();

    /**
     * @return The name of the servers host
     */
    String getHostName();

    /**
     * @return The unique identifier of the host
     */
    UUID getHostUniqueId();

    /**
     * @return If the spectators are allowed
     */
    boolean isSpectator();

    /**
     * @return The duration of the game
     */
    int getGameDuration();

    /**
     * @return The time until the players versus player is enabled
     */
    int getTimeUntilPvP();

    /**
     * @return The time until the border starts shrinking
     */
    int getTimeUntilBorder();

    /**
     * @return The size of the border
     */
    int getBorderSize();

    /**
     * @return If the server is currently whitelisted
     */
    boolean isWhitelisted();

    /**
     * @return If the server is a private server
     */
    boolean isPrivateServer();

    /**
     * @return An unmodifiable collection of players that are whitelisted (their names)
     */
    Collection<String> getWhitelist();

    /**
     * @return An unmodifiable collection of scenarios (their names)
     */
    Collection<String> getScenarios();

    /**
     * @return An unmodifiable collection of players unique identifiers that are in the game
     */
    Collection<UUID> getPlayers();

    /**
     * @return An unmodifiable collection of players that are blacklisted from the server
     */
    Map<UUID, UHCBlacklist> getBlacklist();

    /**
     * @param name The name of the player
     * @return If the player is whitelisted
     */
    boolean isWhitelisted(String name);
}
