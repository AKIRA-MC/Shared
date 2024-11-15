package fr.akiramc.shared.mongo.collections;

import com.mongodb.client.model.Filters;
import com.mongodb.client.result.UpdateResult;
import fr.akiramc.shared.connection.ClientConnectionHandler;
import fr.akiramc.shared.connection.ProxyConnectionResult;
import fr.akiramc.shared.mongo.MongoCollection;
import fr.akiramc.shared.mongo.MongoHandler;
import org.bson.Document;
import reactor.core.publisher.Mono;

public class IpInfoCollection extends MongoCollection {
    public IpInfoCollection(MongoHandler mongoHandler) {
        super("whitelisted_addresses", mongoHandler);
    }

    public Mono<UpdateResult> saveIpInfo(ProxyConnectionResult result) {
        return replace(Filters.eq("_id", result.getIp()), result, true);
    }

    public Mono<Document> removeIpInfo(ProxyConnectionResult result) {
        return delete(Filters.eq("_id", result.getIp()));
    }

    public Mono<UpdateResult> whitelistIp(String ip) {
        return replace(Filters.eq("_id", ip), new ProxyConnectionResult(ClientConnectionHandler.OK, ip, true), true);
    }
}
