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
}
