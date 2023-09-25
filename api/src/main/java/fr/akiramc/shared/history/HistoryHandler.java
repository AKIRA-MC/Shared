package fr.akiramc.shared.history;


import java.util.Collection;
import java.util.UUID;
import java.util.function.Consumer;

public interface HistoryHandler {

    Collection<History> getLoadedHistory();

    History getHistory(UUID id);

    void loadHistory(Collection<UUID> uuids, Consumer<History> consumer);

    void loadHistoryFromPlayer(UUID player, Consumer<History> consumer);

    void saveHistory(History history);

}
