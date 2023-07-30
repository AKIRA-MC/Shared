package fr.rhodless.shared.mongo.collections;

import com.mongodb.client.model.Filters;
import com.mongodb.client.result.UpdateResult;
import fr.rhodless.shared.mongo.MongoCollection;
import fr.rhodless.shared.mongo.MongoHandler;
import fr.rhodless.shared.punishment.ClientPunishment;
import org.bson.Document;
import reactor.core.publisher.Mono;

import java.util.UUID;

public class PunishmentsCollection extends MongoCollection {
    public PunishmentsCollection(MongoHandler mongoHandler) {
        super("punishments", mongoHandler);
    }

    public Mono<UpdateResult> savePunishment(ClientPunishment punishment) {
        return replace(Filters.eq("_id", punishment.getId().toString()), punishment, true);
    }

    public Mono<Document> deletePunishment(UUID id) {
        return delete(Filters.eq("_id", id.toString()));
    }
}
