package fr.akiramc.shared.server.bukkit.impl.game;

import fr.akiramc.shared.server.bukkit.BukkitServerData;

import java.util.Collection;
import java.util.UUID;

public interface GameServerData extends BukkitServerData {
    /**
     * @return The game mode of the server
     */
    MiniGameGameMode getGameMode();

    /**
     * @return The game state of the server
     */
    MiniGameGameState getGameState();

    /**
     * @return The name of the servers host
     */
    String getHostName();

    /**
     * @return The unique identifier of the host
     */
    UUID getHostUniqueId();

    /**
     * @return If the game is hosted
     */
    boolean isHostedGame();

    /**
     * @return The list of players that are whitelisted
     */
    Collection<String> getWhitelist();
}
