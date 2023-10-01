package fr.akiramc.shared.history;

import com.hazelcast.map.IMap;
import fr.akiramc.shared.API;
import fr.akiramc.shared.ClientAPI;
import fr.akiramc.shared.hazelcast.HazelcastHandler;
import fr.akiramc.shared.history.defaults.UHCHistory;
import fr.akiramc.shared.history.list.ClientUHCHistory;
import fr.akiramc.shared.history.profile.defaults.list.ClientJJKHistoryProfile;
import fr.akiramc.shared.history.profile.defaults.list.JJKHistoryProfile;
import lombok.Getter;

import java.util.*;
import java.util.function.Consumer;

@Getter
public class ClientHistoryHandler implements HistoryHandler {
    private final ClientAPI clientAPI;

    private final Map<UUID, History> loadedHistoryMap = new HashMap<>();
    private final IMap<UUID, ClientHistory> history;

    public ClientHistoryHandler(ClientAPI clientAPI) {
        this.clientAPI = clientAPI;

        this.history = clientAPI.getHazelcastHandler().getHzcInstance().getMap(HazelcastHandler.HISTORY_MAP);
    }

    @Override
    public Collection<History> getLoadedHistory() {
        return Collections.unmodifiableCollection(loadedHistoryMap.values());
    }

    @Override
    public History getHistory(UUID id) {
        return loadedHistoryMap.get(id);
    }

    @Override
    public void loadHistory(Collection<UUID> uuids, Consumer<History> consumer) {
        for (UUID id : uuids) {
            if (this.loadedHistoryMap.containsKey(id)) {
                consumer.accept(this.loadedHistoryMap.get(id));
            } else {
                this.history.getAsync(id).thenAccept(history -> {
                    if (history != null) {
                        this.loadedHistoryMap.put(history.getId(), history);
                    }
                    consumer.accept(history);
                });
            }
        }
    }

    @Override
    public void loadHistoryFromPlayer(UUID player, Consumer<History> consumer) {
        API.getProfileHandler().loadProfile(player, profile -> {
            if (profile == null) {
                consumer.accept(null);
                return;
            }

            loadHistory(profile.getHistory().getHistoryIds(), consumer);
        });
    }

    @Override
    public void saveHistory(History history) {
        this.history.putAsync(history.getId(), (ClientHistory) history);

        this.clientAPI.getMongoHandler().getHistoryCollection().saveHistory((ClientHistory) history).subscribe();
    }

    @Override
    public UHCHistory createUHCHistory(UUID id, HistoryGameMode historyGameMode, long startedTime, long endedTimes) {
        return new ClientUHCHistory(id, historyGameMode, startedTime, endedTimes);
    }

    public JJKHistoryProfile createJJKHistoryProfile(UUID uuid) {
        return new ClientJJKHistoryProfile(uuid);
    }
}
