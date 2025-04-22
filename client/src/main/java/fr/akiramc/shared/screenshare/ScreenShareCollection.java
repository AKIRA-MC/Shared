package fr.akiramc.shared.screenshare;

import com.mongodb.client.model.Filters;
import com.mongodb.client.result.UpdateResult;
import fr.akiramc.shared.mongo.MongoCollection;
import fr.akiramc.shared.mongo.MongoHandler;
import org.bson.Document;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

public class ScreenShareCollection extends MongoCollection {
    public ScreenShareCollection(MongoHandler mongoHandler) {
        super("screenshare", mongoHandler);
    }

    public Mono<UpdateResult> saveScreenShare(ScreenShare screenShare) {
        return replace(Filters.eq("_id", screenShare.getPlayer().toString()), screenShare, true);
    }

    public Mono<Document> deleteScreenShare(ScreenShare screenShare) {
        return delete(Filters.eq("_id", screenShare.getPlayer().toString()));
    }

    public Flux<ClientScreenShare> findScreenShares() {
        return Flux.from(collection.find())
                .map(document -> GSON.fromJson(document.toJson(JSON_WRITER_SETTINGS), ClientScreenShare.class));
    }
}
