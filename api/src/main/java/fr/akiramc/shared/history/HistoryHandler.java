package fr.akiramc.shared.history;

import fr.akiramc.shared.history.data.HistoryData;
import fr.akiramc.shared.history.defaults.HistoryJJK;
import fr.akiramc.shared.history.defaults.HistoryJumpForce;

import java.util.UUID;
import java.util.function.Consumer;

public interface HistoryHandler {
    void loadHistory(UUID id, Consumer<HistoryData<?>> consumer);

    void loadHistoryFromPlayer(UUID player, Consumer<HistoryData<?>> consumer);

    void saveHistory(HistoryData<?> historyData);

    HistoryData<HistoryJJK> createJJKHistory();

    HistoryData<HistoryJumpForce> createJumpForceHistory();
}
