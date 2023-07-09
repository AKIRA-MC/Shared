package fr.rhodless.shared.mongo.collections;

import com.mongodb.client.model.Filters;
import com.mongodb.client.result.UpdateResult;
import fr.rhodless.shared.mongo.MongoCollection;
import fr.rhodless.shared.mongo.MongoHandler;
import fr.rhodless.shared.rank.ClientRank;
import org.bson.Document;
import reactor.core.publisher.Mono;

public class RankCollection extends MongoCollection {
    public RankCollection(MongoHandler mongoHandler) {
        super("ranks", mongoHandler);
    }

    public Mono<ClientRank> loadRank(String id) {
        return findOne(ClientRank.class, Filters.eq("_id", id));
    }

    public Mono<Boolean> exists(String id) {
        return count(Filters.eq("_id", id)).map(count -> count > 0);
    }

    public Mono<UpdateResult> saveRank(ClientRank clientRank) {
        return replace(Filters.eq("_id", clientRank.getId()), clientRank, true);
    }

    public Mono<Document> deleteRank(String id) {
        return delete(Filters.eq("_id", id));
    }
}
