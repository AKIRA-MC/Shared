package fr.rhodless.shared.mongo.collections;

import com.mongodb.client.model.Filters;
import com.mongodb.client.result.UpdateResult;
import fr.rhodless.shared.antivpn.ClientVPNResult;
import fr.rhodless.shared.antivpn.IPType;
import fr.rhodless.shared.mongo.MongoCollection;
import fr.rhodless.shared.mongo.MongoHandler;
import org.bson.Document;
import reactor.core.publisher.Mono;

import java.util.Objects;
import java.util.UUID;

import static fr.rhodless.shared.antivpn.ClientAntiVPNHandler.BYPASS_KEY;

public class WhitelistedIpsCollection extends MongoCollection {
    public WhitelistedIpsCollection(MongoHandler mongoHandler) {
        super("whitelistedIps", mongoHandler);
    }

    public Mono<Boolean> exists(String ip) {
        return findOne(ClientVPNResult.class, Filters.eq("_id", ip)).map(Objects::nonNull);
    }

    public Mono<UpdateResult> save(String ip) {
        return replace(Filters.eq("_id", ip), new ClientVPNResult(ip, BYPASS_KEY, -1, BYPASS_KEY, IPType.NORMAL), true);
    }

    public Mono<Document> remove(String ip) {
        return delete(Filters.eq("_id", ip));
    }
}
