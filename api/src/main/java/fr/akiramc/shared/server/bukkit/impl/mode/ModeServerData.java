package fr.akiramc.shared.server.bukkit.impl.mode;

import fr.akiramc.shared.mode.Mode;
import fr.akiramc.shared.server.bukkit.BukkitServerData;

import java.util.Collection;
import java.util.UUID;

public interface ModeServerData extends BukkitServerData {
    <T extends Mode> T getGameMode();

    boolean isPrivateServer();

    ModeStatus getStatus();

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
     * Returns if the player is whitelisted
     *
     * @param name The name of the player
     * @return If the player is whitelisted
     */
    boolean isWhitelisted(String name);

    /**
     * Returns if the server is currently whitelisted
     *
     * @return If the server is currently whitelisted
     */
    boolean isWhitelisted();

    /**
     * Returns an unmodifiable collection of players that are whitelisted (their names)
     *
     * @return An unmodifiable collection of players that are whitelisted (their names)
     */
    Collection<String> getWhitelist();

    /**
     * Returns an unmodifiable collection of players unique identifiers that are in the game
     *
     * @return An unmodifiable collection of players unique identifiers that are in the game
     */
    Collection<UUID> getPlayers();
}
