package fr.akiramc.shared.match;

import com.hazelcast.map.IMap;
import fr.akiramc.shared.API;
import fr.akiramc.shared.ClientAPI;
import fr.akiramc.shared.hazelcast.HazelcastHandler;
import fr.akiramc.shared.match.data.ClientMatchData;
import fr.akiramc.shared.match.data.MatchData;
import fr.akiramc.shared.match.defaults.MatchAS;
import fr.akiramc.shared.match.defaults.MatchJJK;
import fr.akiramc.shared.match.defaults.MatchUHC;
import fr.akiramc.shared.match.impl.*;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;

import java.util.*;
import java.util.function.Consumer;

@Getter
@RequiredArgsConstructor
public class ClientMatchHandler implements MatchHandler {

    private final ClientAPI clientAPI;
    private final IMap<UUID, ClientMatchData<?>> matchCache;

    public ClientMatchHandler(ClientAPI clientAPI) {
        this.clientAPI = clientAPI;
        this.matchCache = clientAPI.getHazelcastHandler().getMap(HazelcastHandler.MATCH_MAP);
    }

    @Override
    public Collection<MatchData<?>> getMatches(Collection<UUID> ids) {
        return this.loadMatchResultSync(new ArrayList<>(ids));
    }

    @Override
    public MatchData<?> getMatch(UUID id) {
        return this.loadMatchResultSync(id);
    }

    @Override
    public <T extends Match> MatchData<T> getMatch(UUID id, Class<T> type) {
        return (MatchData<T>) this.loadMatchResultSync(id);
    }

    @Override
    public void loadMatch(UUID id, Consumer<MatchData<?>> consumer) {
        this.loadMatchResult(consumer, id);
    }

    @Override
    public void loadMatchFromPlayer(UUID player, Consumer<MatchData<?>> consumer) {
        API.getProfileHandler().loadProfile(player, profile -> {
            if (profile == null) {
                consumer.accept(null);
                return;
            }

            profile.getMatch().getMatchIds().forEach(uuid -> this.loadMatch(uuid, consumer));
        });
    }

    private void loadMatchResult(Consumer<MatchData<?>> consumer, UUID uniqueId) {
        if (this.matchCache.containsKey(uniqueId)) {
            try {
                this.matchCache.getAsync(uniqueId).thenAccept(consumer).exceptionally(throwable -> {
                    throwable.printStackTrace();
                    return null;
                });
                return;
            } catch (Exception e) {
                e.printStackTrace();
                this.matchCache.removeAsync(uniqueId);
            }
        }

        this.loadFromMongo(consumer, uniqueId);
    }

    private MatchData<?> loadMatchResultSync(UUID uniqueId) {
        if (this.matchCache.containsKey(uniqueId)) {
            return this.matchCache.get(uniqueId);
        }

        var data = this.loadFromMongoSync(uniqueId);
        if (data != null) {
            this.matchCache.putAsync(uniqueId, data);
        }
        return data;
    }

    private List<MatchData<?>> loadMatchResultSync(List<UUID> uniqueIds) {
        List<MatchData<?>> loaded = new ArrayList<>();

        for (UUID uniqueId : uniqueIds) {
            if (this.matchCache.containsKey(uniqueId)) {
                loaded.add(this.matchCache.get(uniqueId));
            }
        }

        for (MatchData<?> data : loaded) {
            uniqueIds.remove(data.getId());
        }

        return this.loadFromMongoSync(uniqueIds, loaded);
    }

    private void loadFromMongo(Consumer<MatchData<?>> consumer, UUID uniqueId) {
        this.clientAPI.getMongoHandler().getMatchCollection().loadMatch(uniqueId).doOnError(Throwable::printStackTrace).subscribe(matchData -> {
            if (matchData != null) {
                consumer.accept(matchData);
                this.matchCache.putAsync(uniqueId, matchData);
            } else {
                consumer.accept(null);
            }
        });
    }

    private ClientMatchData<?> loadFromMongoSync(UUID uniqueId) {
        return this.clientAPI.getMongoHandler().getMatchCollection().loadMatch(uniqueId).block();
    }

    private List<MatchData<?>> loadFromMongoSync(List<UUID> toLoad, List<MatchData<?>> loaded) {
        loaded.addAll(Objects.requireNonNull(this.clientAPI.getMongoHandler().getMatchCollection().findMatches(toLoad)
                .doOnNext(matchData -> {
                    if (matchData != null) {
                        this.matchCache.putAsync(matchData.getId(), matchData);
                    }
                })
                .doOnError(Throwable::printStackTrace)
                .collectList().block()
        ));

        return loaded;
    }

    @Override
    public void saveMatch(MatchData<?> matchData) {
        this.matchCache.putAsync(matchData.getId(), (ClientMatchData<?>) matchData);
        this.clientAPI.getMongoHandler().getMatchCollection().saveMatch((ClientMatchData<?>) matchData).subscribe();
    }

    @Override
    public void deleteMatch(UUID id) {
        this.matchCache.removeAsync(id);
        this.clientAPI.getMongoHandler().getMatchCollection().deleteMatch(id).subscribe();
    }

    @Override
    public MatchData<MatchJJK> createJJKMatch() {
        return new ClientMatchData(UUID.randomUUID(), MatchType.JJK, new ClientMatchJJK(), System.currentTimeMillis());
    }

    @Override
    public MatchData<MatchAS> createASMatch() {
        return new ClientMatchData(UUID.randomUUID(), MatchType.ALL_STARS, new ClientMatchAS(), System.currentTimeMillis());
    }

    @Override
    public MatchData<MatchUHC> createClassicMatch() {
        return new ClientMatchData(UUID.randomUUID(), MatchType.CLASSIC, new ClientMatchClassic(), System.currentTimeMillis());
    }

    @Override
    public MatchData<MatchUHC> createTaupeGunMatch() {
        return new ClientMatchData(UUID.randomUUID(), MatchType.TAUPE_GUN, new ClientMatchTaupeGun(), System.currentTimeMillis());
    }

    @Override
    public MatchData<MatchUHC> createSwitchMatch() {
        return new ClientMatchData(UUID.randomUUID(), MatchType.SWITCH, new ClientMatchSwitch(), System.currentTimeMillis());
    }

    @Override
    @SneakyThrows
    public <T extends Match> MatchData<T> createMatch(Class<T> type) {
        MatchType matchType = MatchType.fromClass(type);

        if (matchType == null) {
            return null;
        }

        return new ClientMatchData(UUID.randomUUID(), matchType, matchType.getMatchClass().newInstance(), System.currentTimeMillis());
    }
}
