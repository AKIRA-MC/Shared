package fr.akiramc.shared.mongo.collections;

import com.mongodb.client.model.Filters;
import com.mongodb.client.result.UpdateResult;
import fr.akiramc.shared.history.ClientHistory;
import fr.akiramc.shared.history.list.ClientUHCHistory;
import fr.akiramc.shared.mongo.MongoCollection;
import fr.akiramc.shared.mongo.MongoHandler;
import org.bson.Document;
import reactor.core.publisher.Mono;

import java.util.UUID;

public class HistoryCollection extends MongoCollection {

    public HistoryCollection(MongoHandler mongoHandler) {
        super("history", mongoHandler);
    }

    public Mono<ClientUHCHistory> loadHistory(UUID uuid) {
        return findOne(ClientUHCHistory.class, Filters.eq("_id", uuid.toString()));
    }

    public Mono<UpdateResult> saveHistory(ClientHistory clientHistory) {
        return replace(Filters.eq("_id", clientHistory.getId().toString()), clientHistory, true);
    }

    public Mono<Document> deleteHistory(UUID id) {
        return delete(Filters.eq("_id", id.toString()));
    }
}
