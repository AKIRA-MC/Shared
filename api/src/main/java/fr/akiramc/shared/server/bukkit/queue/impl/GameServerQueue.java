package fr.akiramc.shared.server.bukkit.queue.impl;

import fr.akiramc.shared.server.bukkit.impl.mode.game.GameServerData;
import fr.akiramc.shared.server.bukkit.queue.ServerQueue;

import java.util.List;

/**
 * Represents a queue for mini-game servers
 */
public interface GameServerQueue extends ModeServerQueue {
    /**
     * Get the list of mini-game servers with a queue
     *
     * @return The list of mini-game servers with a queue
     */
    List<GameServerData> getServers();

    /**
     * Get if a server should be created
     *
     * @return If a server should be created
     */
    boolean shouldCreateServer();
}
