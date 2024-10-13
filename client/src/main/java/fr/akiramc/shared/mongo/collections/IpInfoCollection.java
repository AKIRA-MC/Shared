package fr.akiramc.shared.mongo.collections;

import com.mongodb.client.model.Filters;
import com.mongodb.client.result.UpdateResult;
import fr.akiramc.shared.connection.AddressType;
import fr.akiramc.shared.connection.ClientConnectionResult;
import fr.akiramc.shared.mongo.MongoCollection;
import fr.akiramc.shared.mongo.MongoHandler;
import org.bson.Document;
import reactor.core.publisher.Mono;

import static fr.akiramc.shared.connection.ClientConnectionHandler.BYPASS_KEY;

public class IpInfoCollection extends MongoCollection {
    public IpInfoCollection(MongoHandler mongoHandler) {
        super("whitelisted_addresses", mongoHandler);
    }

    public Mono<UpdateResult> saveIpInfo(ClientConnectionResult result) {
        return replace(Filters.eq("_id", result.getIp()), result, true);
    }

    public Mono<Document> removeIpInfo(ClientConnectionResult result) {
        return delete(Filters.eq("_id", result.getIp()));
    }

    public Mono<UpdateResult> whitelistIp(String ip) {
        return replace(Filters.eq("_id", ip), new ClientConnectionResult(ip, BYPASS_KEY, -1, BYPASS_KEY, AddressType.NORMAL), true);
    }
}
