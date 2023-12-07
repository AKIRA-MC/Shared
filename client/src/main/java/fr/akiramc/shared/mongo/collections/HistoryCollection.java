package fr.akiramc.shared.mongo.collections;

import com.mongodb.client.model.Filters;
import com.mongodb.client.result.UpdateResult;
import fr.akiramc.shared.history.data.ClientHistoryData;
import fr.akiramc.shared.mongo.MongoCollection;
import fr.akiramc.shared.mongo.MongoHandler;
import org.bson.Document;
import reactor.core.publisher.Mono;

import java.util.UUID;

public class HistoryCollection extends MongoCollection {

    public HistoryCollection(MongoHandler mongoHandler) {
        super("history", mongoHandler);
    }

    public Mono<ClientHistoryData> loadHistory(UUID id) {
        return findOne(ClientHistoryData.class, Filters.eq("_id", id.toString()));
    }

    public Mono<UpdateResult> saveHistory(ClientHistoryData<?> historyData) {
        return replace(Filters.eq("_id", historyData.getId().toString()), historyData, true);
    }

    public Mono<Document> deleteHistory(UUID id) {
        return delete(Filters.eq("_id", id.toString()));
    }
}
