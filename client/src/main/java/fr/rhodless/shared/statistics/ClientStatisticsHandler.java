package fr.rhodless.shared.statistics;

import com.hazelcast.map.IMap;
import fr.rhodless.shared.ClientAPI;
import fr.rhodless.shared.hazelcast.HazelcastHandler;
import fr.rhodless.shared.statistics.model.ClientStatisticModel;
import fr.rhodless.shared.statistics.model.StatisticModel;

import java.util.UUID;
import java.util.function.Consumer;

public class ClientStatisticsHandler implements StatisticsHandler {
    private final ClientAPI clientAPI;

    private final IMap<UUID, ClientStatisticModel> statisticsMap;

    public ClientStatisticsHandler(ClientAPI clientAPI) {
        this.clientAPI = clientAPI;

        this.statisticsMap = clientAPI.getHazelcastHandler().getHzcInstance().getMap(HazelcastHandler.STATISTICS_MAP);
    }


    @Override
    public void getModel(UUID playerId, Consumer<StatisticModel> consumer) {
        if (!statisticsMap.containsKey(playerId)) {
            clientAPI.getMongoHandler().getStatisticCollection().loadStatistic(playerId).subscribe(model -> {
                if (model == null) {
                   model = new ClientStatisticModel(playerId);
                }

                statisticsMap.putAsync(playerId, model);
                consumer.accept(model);

                clientAPI.getMongoHandler().getStatisticCollection().updateStatistic(model).subscribe();
            });
        }

        statisticsMap.getAsync(playerId).thenAccept(consumer);
    }

    @Override
    public void updateModel(UUID playerId, StatisticModel model) {
        statisticsMap.putAsync(playerId, (ClientStatisticModel) model);
    }
}
