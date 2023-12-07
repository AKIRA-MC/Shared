package fr.akiramc.shared.mongo.collections;

import com.google.gson.reflect.TypeToken;
import com.mongodb.client.model.Filters;
import com.mongodb.client.result.UpdateResult;
import com.mongodb.reactivestreams.client.FindPublisher;
import fr.akiramc.shared.history.ClientHistory;
import fr.akiramc.shared.history.HistoryType;
import fr.akiramc.shared.history.data.ClientHistoryData;
import fr.akiramc.shared.history.impl.ClientHistoryJJK;
import fr.akiramc.shared.mongo.MongoCollection;
import fr.akiramc.shared.mongo.MongoHandler;
import org.bson.Document;
import reactor.core.publisher.Mono;

import java.lang.reflect.Type;
import java.util.UUID;

public class HistoryCollection extends MongoCollection {

    public HistoryCollection(MongoHandler mongoHandler) {
        super("history", mongoHandler);
    }

    public Mono<ClientHistoryData<? extends ClientHistory>> loadHistory(UUID id) {
        FindPublisher<Document> req = collection.find(Filters.eq("_id", id.toString()));

        return Mono.from(req.first()).map(document -> {
            HistoryType historyType = HistoryType.valueOf(document.getString("type"));
            Class<? extends ClientHistory> clientHistoryClass = historyType.getClientHistoryClass();

            Type type = TypeToken.getParameterized(ClientHistoryData.class, clientHistoryClass).getType();
            return GSON.fromJson(document.toJson(JSON_WRITER_SETTINGS), type);
        });
    }

    public Mono<UpdateResult> saveHistory(ClientHistoryData<?> historyData) {
        return replace(Filters.eq("_id", historyData.getId().toString()), historyData, true);
    }

    public Mono<Document> deleteHistory(UUID id) {
        return delete(Filters.eq("_id", id.toString()));
    }
}
