package fr.akiramc.shared.history.win;

import java.util.Collection;
import java.util.Set;
import java.util.UUID;

public interface HistoryWinData {
    /**
     * @return The winners of the game
     */
    Collection<UUID> getWinners();

    /**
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
