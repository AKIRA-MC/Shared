package fr.akiramc.shared.server.bukkit.impl.game;

import fr.akiramc.shared.server.bukkit.BukkitServerData;

import java.util.Collection;
import java.util.UUID;

/**
 * Represents the data of a mini-game server
 */
public interface GameServerData extends BukkitServerData {
    /**
     * Returns the game mode of the server
     *
     * @return The game mode of the server
     */
    MiniGameGameMode getGameMode();

    /**
     * Returns the game state of the server
     *
     * @return The game state of the server
     */
    MiniGameGameState getGameState();

    /**
     * Returns the name of the servers host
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
     * Returns if the game is hosted
     *
     * @return If the game is hosted
     */
    boolean isHostedGame();

    /**
     * Returns the list of players that are whitelisted
     *
     * @return The list of players that are whitelisted
     */
    Collection<String> getWhitelist();
}
