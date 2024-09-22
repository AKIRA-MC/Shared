package fr.akiramc.shared.statistics;

import com.hazelcast.map.IMap;
import fr.akiramc.shared.ClientAPI;
import fr.akiramc.shared.hazelcast.HazelcastHandler;
import fr.akiramc.shared.statistics.model.ClientStatisticModel;
import fr.akiramc.shared.statistics.model.StatisticModel;
import lombok.Getter;

import java.util.UUID;
import java.util.function.Consumer;

@Getter
public class ClientStatisticsHandler implements StatisticsHandler {
    public static final StatisticModel EMPTY_MODEL = new ClientStatisticModel(UUID.randomUUID());

    private final ClientAPI clientAPI;

    private final IMap<UUID, ClientStatisticModel> statisticsMap;

    public ClientStatisticsHandler(ClientAPI clientAPI) {
        this.clientAPI = clientAPI;

        this.statisticsMap = clientAPI.getHazelcastHandler().getMap(HazelcastHandler.STATISTICS_MAP);
    }

    @Override
    public void loadModel(UUID playerId, Consumer<StatisticModel> consumer) {
        if (clientAPI.getProfileHandler().getDisguiseFakeProfilesUniqueId().containsKey(playerId)) {
            consumer.accept(EMPTY_MODEL);
            return;
        }

        if (!statisticsMap.containsKey(playerId)) {
            clientAPI.getMongoHandler().getStatisticCollection().loadStatistic(playerId).doOnError(Throwable::printStackTrace).toFuture().thenAccept(model -> {
                if (model == null) {
                    model = new ClientStatisticModel(playerId);
                    clientAPI.getMongoHandler().getStatisticCollection().updateStatistic(model).subscribe();
                }

                statisticsMap.putAsync(playerId, model);
                consumer.accept(model);
            });
        }

        statisticsMap.getAsync(playerId).thenAccept(consumer);
    }

    @Override
    public void updateModel(UUID playerId, StatisticModel model) {
        statisticsMap.putAsync(playerId, (ClientStatisticModel) model);
        clientAPI.getMongoHandler().getStatisticCollection().updateStatistic((ClientStatisticModel) model).doOnError(Throwable::printStackTrace).subscribe();
    }

    @Override
    public StatisticModel loadModelSync(UUID playerId) {
        if (clientAPI.getProfileHandler().getDisguiseFakeProfilesUniqueId().containsKey(playerId)) {
            return EMPTY_MODEL;
        }

        if (!statisticsMap.containsKey(playerId)) {
            var stats = clientAPI.getMongoHandler().getStatisticCollection().loadStatistic(playerId).block();
            if (stats == null) {
                stats = new ClientStatisticModel(playerId);
                clientAPI.getMongoHandler().getStatisticCollection().updateStatistic(stats).subscribe();
            }

            statisticsMap.putAsync(playerId, stats);
            return stats;
        }

        return statisticsMap.get(playerId);
    }
}
