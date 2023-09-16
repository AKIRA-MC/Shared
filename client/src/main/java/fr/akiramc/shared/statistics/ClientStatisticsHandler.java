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
    private final ClientAPI clientAPI;

    private final IMap<UUID, ClientStatisticModel> statisticsMap;

    public ClientStatisticsHandler(ClientAPI clientAPI) {
        this.clientAPI = clientAPI;

        this.statisticsMap = clientAPI.getHazelcastHandler().getHzcInstance().getMap(HazelcastHandler.STATISTICS_MAP);
    }


    @Override
    public void loadModel(UUID playerId, Consumer<StatisticModel> consumer) {
        if (!statisticsMap.containsKey(playerId)) {
            clientAPI.getMongoHandler().getStatisticCollection().loadStatistic(playerId).toFuture().thenAccept(model -> {
                System.out.println("Loading statistic for " + playerId);
                if (model == null) {
                    System.out.println("Creating statistic for " + playerId);
                    model = new ClientStatisticModel(playerId);

                    clientAPI.getMongoHandler().getStatisticCollection().updateStatistic(model).subscribe();
                }

                System.out.println("Putting statistic for " + playerId);
                statisticsMap.putAsync(playerId, model);
                consumer.accept(model);
            });
        }

        statisticsMap.getAsync(playerId).thenAccept(consumer);
    }

    @Override
    public void updateModel(UUID playerId, StatisticModel model) {
        statisticsMap.putAsync(playerId, (ClientStatisticModel) model);
        clientAPI.getMongoHandler().getStatisticCollection().updateStatistic((ClientStatisticModel) model).subscribe();
    }
}
