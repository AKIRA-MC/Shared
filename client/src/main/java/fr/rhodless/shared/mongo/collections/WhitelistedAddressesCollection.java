package fr.rhodless.shared.mongo.collections;

import com.mongodb.client.model.Filters;
import com.mongodb.client.result.UpdateResult;
import fr.rhodless.shared.antivpn.ClientVPNResult;
import fr.rhodless.shared.antivpn.IPType;
import fr.rhodless.shared.mongo.MongoCollection;
import fr.rhodless.shared.mongo.MongoHandler;
import org.bson.Document;
import reactor.core.publisher.Mono;

import static fr.rhodless.shared.antivpn.ClientAntiVPNHandler.BYPASS_KEY;

public class WhitelistedAddressesCollection extends MongoCollection {
    public WhitelistedAddressesCollection(MongoHandler mongoHandler) {
        super("whitelisted_addresses", mongoHandler);
    }

    public Mono<UpdateResult> saveAddress(String ip) {
        return replace(Filters.eq("_id", ip), new ClientVPNResult(ip, BYPASS_KEY, -1, BYPASS_KEY, IPType.NORMAL), true);
    }

    public Mono<Document> removeAddress(String ip) {
        return delete(Filters.eq("_id", ip));
    }
}
