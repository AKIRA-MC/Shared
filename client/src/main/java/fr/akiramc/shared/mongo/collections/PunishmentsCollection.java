package fr.akiramc.shared.mongo.collections;

import com.mongodb.client.model.Filters;
import com.mongodb.client.result.UpdateResult;
import fr.akiramc.shared.mongo.MongoCollection;
import fr.akiramc.shared.mongo.MongoHandler;
import fr.akiramc.shared.profile.ClientProfile;
import fr.akiramc.shared.punishment.ClientPunishment;
import fr.akiramc.shared.punishment.ClientPunishmentHandler;
import org.bson.Document;
import org.bson.conversions.Bson;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.nio.channels.MembershipKey;
import java.util.Arrays;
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

    public Mono<Long> countValidPunishments() {
        long currentTime = System.currentTimeMillis();

        return count(Filters.and(
                Filters.eq("type", "BAN"),
                Filters.or(
                        Filters.not(Filters.exists("valid")),
                        Filters.eq("valid", true)
                ),
                Filters.or(
                        Filters.eq("duration", "-1"),
                        Filters.expr(
                                new Document("$gte", Arrays.asList(
                                        new Document("$add", Arrays.asList(
                                                new Document("$toLong", "$creationTime"),
                                                new Document("$toLong", "$duration")
                                        )),
                                        currentTime
                                ))
                        )
                )
        ));
    }

    public Flux<ClientPunishment> findValidPunishments(int limit, int skip) {
        long currentTime = System.currentTimeMillis();

        Bson query = Filters.and(
                Filters.eq("type", "BAN"),
                Filters.or(
                        Filters.not(Filters.exists("valid")),
                        Filters.eq("valid", true)
                ),
                Filters.or(
                        Filters.eq("duration", "-1"),
                        Filters.expr(
                                new Document("$gte", Arrays.asList(
                                        new Document("$add", Arrays.asList(
                                                new Document("$toLong", "$creationTime"),
                                                new Document("$toLong", "$duration")
                                        )),
                                        currentTime
                                ))
                        ))
        );

        return Flux.from(collection.find(query).skip(skip).limit(limit).sort(Filters.eq("creationTime", -1)))
                .map(document -> GSON.fromJson(document.toJson(JSON_WRITER_SETTINGS), ClientPunishment.class));
    }

    public Mono<ClientPunishment> loadPunishment(UUID id) {
        return findOne(ClientPunishment.class, Filters.eq("_id", id.toString()));
    }
}
