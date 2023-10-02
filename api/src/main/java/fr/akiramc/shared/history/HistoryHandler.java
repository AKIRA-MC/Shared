package fr.akiramc.shared.history;


import fr.akiramc.shared.history.defaults.UHCHistory;
import fr.akiramc.shared.history.profile.defaults.list.JJKHistoryProfile;

import java.util.Collection;
import java.util.UUID;
import java.util.function.Consumer;

public interface HistoryHandler {

    Collection<History> getLoadedHistory();

    History getHistory(UUID id);

    void loadHistory(UUID uuid, Consumer<History> consumer);

    void loadHistoryFromPlayer(UUID player, Consumer<History> consumer);

    void saveHistory(History history);

    UHCHistory createUHCHistory(UUID id, HistoryGameMode historyGameMode, long startedTime, long endedTime);

    JJKHistoryProfile createJJKHistoryProfile(UUID uuid);

}
