package fr.akiramc.shared.history;

import com.hazelcast.map.IMap;
import fr.akiramc.shared.API;
import fr.akiramc.shared.ClientAPI;
import fr.akiramc.shared.hazelcast.HazelcastHandler;
import fr.akiramc.shared.history.data.ClientHistoryData;
import fr.akiramc.shared.history.data.HistoryData;
import fr.akiramc.shared.history.defaults.HistoryAllStars;
import fr.akiramc.shared.history.defaults.HistoryJJK;
import fr.akiramc.shared.history.defaults.HistoryWano;
import fr.akiramc.shared.history.impl.ClientHistoryAllStars;
import fr.akiramc.shared.history.impl.ClientHistoryJJK;
import fr.akiramc.shared.history.impl.ClientHistoryWano;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.UUID;
import java.util.function.Consumer;

@Getter
@RequiredArgsConstructor
public class ClientHistoryHandler implements HistoryHandler {

    private final ClientAPI clientAPI;
    private final IMap<UUID, ClientHistoryData<?>> historyCache;

    public ClientHistoryHandler(ClientAPI clientAPI) {
        this.clientAPI = clientAPI;
        this.historyCache = clientAPI.getHazelcastHandler().getMap(HazelcastHandler.HISTORY_MAP);
    }

    @Override
    public void loadHistory(UUID id, Consumer<HistoryData<?>> consumer) {
        this.loadHistoryResult(consumer, id);
    }

    @Override
    public void loadHistoryFromPlayer(UUID player, Consumer<HistoryData<?>> consumer) {
        API.getProfileHandler().loadProfile(player, profile -> {
            if (profile == null) {
                consumer.accept(null);
                return;
            }

            profile.getHistory().getHistoryIds().forEach(uuid -> this.loadHistory(uuid, consumer));
        });
    }

    private void loadHistoryResult(Consumer<HistoryData<?>> consumer, UUID uniqueId) {
        if (this.historyCache.containsKey(uniqueId)) {
            try {
                this.historyCache.getAsync(uniqueId).thenAccept(consumer).exceptionally(throwable -> {
                    throwable.printStackTrace();
                    return null;
                });
                return;
            } catch (Exception e) {
                e.printStackTrace();
                this.historyCache.removeAsync(uniqueId);
            }
        }

        this.loadFromMongo(consumer, uniqueId);
    }

    private void loadFromMongo(Consumer<HistoryData<?>> consumer, UUID uniqueId) {
        this.clientAPI.getMongoHandler().getHistoryCollection().loadHistory(uniqueId).doOnError(Throwable::printStackTrace).subscribe(clientHistory -> {
            if (clientHistory != null) {
                consumer.accept(clientHistory);
                this.historyCache.putAsync(uniqueId, clientHistory);
            } else {
                consumer.accept(null);
            }
        });
    }

    @Override
    public void saveHistory(HistoryData<?> historyData) {
        this.historyCache.putAsync(historyData.getId(), (ClientHistoryData<?>) historyData);
        this.clientAPI.getMongoHandler().getHistoryCollection().saveHistory((ClientHistoryData<?>) historyData).subscribe();
    }

    @Override
    public HistoryData<HistoryJJK> createJJKHistory() {
        return new ClientHistoryData(UUID.randomUUID(), HistoryType.JJK, new ClientHistoryJJK(), System.currentTimeMillis());
    }

    @Override
    public HistoryData<HistoryWano> createWanoHistory() {
        return new ClientHistoryData(UUID.randomUUID(), HistoryType.WANO, new ClientHistoryWano(), System.currentTimeMillis());
    }

    @Override
    public HistoryData<HistoryAllStars> createAllStarsHistory() {
        return new ClientHistoryData(UUID.randomUUID(), HistoryType.ALL_STARS, new ClientHistoryAllStars(), System.currentTimeMillis());
    }
}
