package fr.akiramc.shared.server.bukkit.impl.game;

/**
 * The different states of a mini-game.
 */
public enum MiniGameGameState {
    /**
     * The game is waiting for players to join.
     */
    WAITING,
    /**
     * The game is starting.
     */
    STARTING,
    /**
     * The game is playing.
     */
    PLAYING,
    /**
     * The game is finished.
     */
    FINISHED
}
