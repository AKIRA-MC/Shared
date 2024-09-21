package fr.akiramc.shared.mongo.collections;

import com.google.gson.reflect.TypeToken;
import com.mongodb.client.model.Filters;
import com.mongodb.client.result.UpdateResult;
import com.mongodb.reactivestreams.client.FindPublisher;
import fr.akiramc.shared.match.ClientMatch;
import fr.akiramc.shared.match.MatchType;
import fr.akiramc.shared.match.data.ClientMatchData;
import fr.akiramc.shared.mongo.MongoCollection;
import fr.akiramc.shared.mongo.MongoHandler;
import org.bson.Document;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.lang.reflect.Type;
import java.util.List;
import java.util.UUID;

public class MatchCollection extends MongoCollection {

    public MatchCollection(MongoHandler mongoHandler) {
        super("match", mongoHandler);
    }

    public Flux<ClientMatchData<? extends ClientMatch>> findHistories(List<UUID> ids) {
        FindPublisher<Document> req = collection.find(Filters.in("_id", ids.stream().map(UUID::toString).toList()));

        return Flux.from(req).map(document -> {
            MatchType matchType = MatchType.valueOf(document.getString("type"));
            Class<? extends ClientMatch> matchClass = matchType.getMatchClass();

            Type type = TypeToken.getParameterized(ClientMatchData.class, matchClass).getType();
            return GSON.fromJson(document.toJson(JSON_WRITER_SETTINGS), type);
        });
    }

    public Flux<ClientMatchData<? extends ClientMatch>> findHistories() {
        FindPublisher<Document> req = collection.find();

        return Flux.from(req).doOnError(Throwable::printStackTrace).map(document -> {
            MatchType matchType = MatchType.valueOf(document.getString("type"));
            Class<? extends ClientMatch> matchClass = matchType.getMatchClass();

            Type type = TypeToken.getParameterized(ClientMatchData.class, matchClass).getType();
            return GSON.fromJson(document.toJson(JSON_WRITER_SETTINGS), type);
        });
    }

    public Mono<ClientMatchData<? extends ClientMatch>> loadMatch(UUID id) {
        FindPublisher<Document> req = collection.find(Filters.eq("_id", id.toString()));

        return Mono.from(req.first()).map(document -> {
            MatchType matchType = MatchType.valueOf(document.getString("type"));
            Class<? extends ClientMatch> matchClass = matchType.getMatchClass();

            Type type = TypeToken.getParameterized(ClientMatchData.class, matchClass).getType();
            return GSON.fromJson(document.toJson(JSON_WRITER_SETTINGS), type);
        });
    }

    public Mono<UpdateResult> saveMatch(ClientMatchData<?> matchData) {
        return replace(Filters.eq("_id", matchData.getId().toString()), matchData, true);
    }

    public Mono<Document> deleteMatch(UUID id) {
        return delete(Filters.eq("_id", id.toString()));
    }
}
