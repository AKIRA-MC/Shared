package fr.akiramc.shared.mongo.collections;

import com.mongodb.client.model.Filters;
import com.mongodb.client.result.UpdateResult;
import fr.akiramc.shared.antivpn.ClientVPNResult;
import fr.akiramc.shared.antivpn.IPType;
import fr.akiramc.shared.mongo.MongoCollection;
import fr.akiramc.shared.mongo.MongoHandler;
import org.bson.Document;
import reactor.core.publisher.Mono;

import static fr.akiramc.shared.antivpn.ClientAntiVPNHandler.BYPASS_KEY;

public class IpInfoCollection extends MongoCollection {
    public IpInfoCollection(MongoHandler mongoHandler) {
        super("whitelisted_addresses", mongoHandler);
    }

    public Mono<UpdateResult> saveIpInfo(ClientVPNResult result) {
        return replace(Filters.eq("_id", result.getIp()), result, true);
    }

    public Mono<Document> removeIpInfo(ClientVPNResult result) {
        return delete(Filters.eq("_id", result.getIp()));
    }
}
