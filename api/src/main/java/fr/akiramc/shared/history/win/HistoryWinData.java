package fr.akiramc.shared.history.win;

import java.util.Collection;
import java.util.Set;
import java.util.UUID;

public interface HistoryWinData {
    Collection<UUID> getWinners();

    void addWinner(UUID winner);

    void removeWinner(UUID winner);

    void addAllWinners(Set<UUID> winners);
}
