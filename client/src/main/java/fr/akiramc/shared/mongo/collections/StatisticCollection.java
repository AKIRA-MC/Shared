package fr.akiramc.shared.mongo.collections;

import com.mongodb.client.model.Filters;
import com.mongodb.client.result.UpdateResult;
import fr.akiramc.shared.mongo.MongoCollection;
import fr.akiramc.shared.mongo.MongoHandler;
import fr.akiramc.shared.statistics.model.ClientStatisticModel;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

public class StatisticCollection extends MongoCollection {
    public StatisticCollection(MongoHandler mongoHandler) {
        super("statistics", mongoHandler);
    }

    public Flux<ClientStatisticModel> findStatistics() {
        return findAll(ClientStatisticModel.class);
    }

    public Mono<ClientStatisticModel> loadStatistic(UUID playerId) {
        return findOne(ClientStatisticModel.class, Filters.eq("_id", playerId.toString()));
    }

    public Mono<UpdateResult> updateStatistic(ClientStatisticModel model) {
        return replace(Filters.eq("_id", model.getPlayerId().toString()), model, true);
    }
}
