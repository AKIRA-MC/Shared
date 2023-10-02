package fr.akiramc.shared.history;

import com.hazelcast.map.IMap;
import fr.akiramc.shared.API;
import fr.akiramc.shared.ClientAPI;
import fr.akiramc.shared.hazelcast.HazelcastHandler;
import fr.akiramc.shared.history.defaults.UHCHistory;
import fr.akiramc.shared.history.list.ClientUHCHistory;
import fr.akiramc.shared.history.profile.defaults.list.ClientJJKHistoryProfile;
import fr.akiramc.shared.history.profile.defaults.list.JJKHistoryProfile;
import fr.akiramc.shared.history.protocol.HistoryUpdatePacket;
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
    public void loadHistory(UUID id, Consumer<History> consumer) {
        long startTime = System.currentTimeMillis();
        if (this.loadedHistoryMap.containsKey(id)) {
            consumer.accept(this.loadedHistoryMap.get(id));

            System.out.println("Loaded history " + id.toString() + " in " + (System.currentTimeMillis() - startTime)  + "ms (by cache)");
            return;
        }

        this.loadHistoryResult(consumer, id);
    }

    @Override
    public void loadHistoryFromPlayer(UUID player, Consumer<History> consumer) {
        API.getProfileHandler().loadProfile(player, profile -> {
            if (profile == null) {
                consumer.accept(null);
                return;
            }

            profile.getHistory().getHistoryIds().forEach(uuid -> this.loadHistory(uuid, consumer));
        });
    }

    private void loadHistoryResult(Consumer<History> consumer, UUID uniqueId) {
        long startTime = System.currentTimeMillis();
        if (this.history.containsKey(uniqueId)) {
            try {
                this.history.getAsync(uniqueId).thenAccept(clientHistory -> {
                    consumer.accept(clientHistory);
                    System.out.println("Loaded history " + clientHistory.getId().toString() + " in " + (System.currentTimeMillis() - startTime) + "ms (by HazelCast)");
                });
                return;
            } catch (Exception e) {
                e.printStackTrace();
                System.out.println("Failed to load history from HazelCast, removing it and loading from MongoDB");
                this.history.removeAsync(uniqueId);
            }
        }

        this.loadFromMongo(consumer, uniqueId);
    }

    private void loadFromMongo(Consumer<History> consumer, UUID uniqueId) {
        long startTime = System.currentTimeMillis();

        this.clientAPI.getMongoHandler().getHistoryCollection().loadHistory(uniqueId).subscribe(clientHistory -> {
            if (clientHistory != null) {
                this.history.putAsync(uniqueId, clientHistory);
                consumer.accept(clientHistory);
                System.out.println("Loaded history " + clientHistory.getId().toString() + " in " + (System.currentTimeMillis() - startTime) + "ms (by Mongo)");

                this.history.putAsync(uniqueId, clientHistory);
            } else {
                consumer.accept(null);
            }
        });
    }

    @Override
    public void saveHistory(History history) {
        this.history.putAsync(history.getId(), (ClientHistory) history);
        this.clientAPI.getProtocolHandler().sendPacket(new HistoryUpdatePacket((ClientHistory) history));
        this.clientAPI.getMongoHandler().getHistoryCollection().saveHistory((ClientHistory) history).subscribe();
    }

    @Override
    public UHCHistory createUHCHistory(UUID id, HistoryGameMode historyGameMode, long startedTime, long endedTime) {
        return new ClientUHCHistory(id, historyGameMode, startedTime, endedTime);
    }

    public JJKHistoryProfile createJJKHistoryProfile(UUID uuid) {
        return new ClientJJKHistoryProfile(uuid);
    }
}
