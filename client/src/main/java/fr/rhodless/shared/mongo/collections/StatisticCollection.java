package fr.rhodless.shared.mongo.collections;

import com.mongodb.client.model.Filters;
import com.mongodb.client.result.UpdateResult;
import fr.rhodless.shared.mongo.MongoCollection;
import fr.rhodless.shared.mongo.MongoHandler;
import fr.rhodless.shared.statistics.StatisticData;
import fr.rhodless.shared.statistics.model.ClientStatisticModel;
import fr.rhodless.shared.statistics.model.StatisticModel;
import reactor.core.publisher.Mono;

import java.util.UUID;

public class StatisticCollection extends MongoCollection {
    public StatisticCollection(MongoHandler mongoHandler) {
        super("statistics", mongoHandler);
    }

    public Mono<ClientStatisticModel> loadStatistic(UUID playerId) {
        return findOne(ClientStatisticModel.class, Filters.eq("_id", playerId.toString()));
    }

    public Mono<UpdateResult> updateStatistic(ClientStatisticModel model) {
        return replace(Filters.eq("_id", model.getPlayerId().toString()), model, true);
    }
}
