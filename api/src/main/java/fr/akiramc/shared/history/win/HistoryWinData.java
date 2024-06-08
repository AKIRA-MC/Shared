package fr.akiramc.shared.history.win;

import java.util.Collection;
import java.util.Set;
import java.util.UUID;

/**
 * This interface is used to represent the winners of a game in the history system.
 */
public interface HistoryWinData {
    /**
     * Returns the winners of the game
     *
     * @return The winners of the game
     */
    Collection<UUID> getWinners();

    /**
     * Add a winner to the game
     *
     * @param winner The winner of the game to add
     */
    void addWinner(UUID winner);

    /**
     * @param winner The winner of the game to remove
     */
    void removeWinner(UUID winner);

    /**
     * @param winners The winners of the game to add
     */
    void addAllWinners(Set<UUID> winners);
}
