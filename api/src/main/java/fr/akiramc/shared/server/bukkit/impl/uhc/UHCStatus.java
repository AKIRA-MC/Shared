package fr.akiramc.shared.server.bukkit.impl.uhc;

/**
 * The different states of a UHC game.
 */
public enum UHCStatus {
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
