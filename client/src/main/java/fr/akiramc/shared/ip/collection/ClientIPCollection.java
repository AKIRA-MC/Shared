package fr.akiramc.shared.ip.collection;

import com.mongodb.client.model.Filters;
import fr.akiramc.shared.ip.ClientIP;
import fr.akiramc.shared.mongo.MongoCollection;
import fr.akiramc.shared.mongo.MongoHandler;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.Date;
import java.util.UUID;

public class ClientIPCollection extends MongoCollection {
    public ClientIPCollection(MongoHandler mongoHandler) {
        super("client_ips", mongoHandler);
    }

    public Mono<Void> saveClientIP(ClientIP clientIP) {
        return replace(Filters.eq("_id", clientIP.getId().toString()), clientIP, true)
                .then();
    }

    public Mono<ClientIP> loadClientIP(UUID id) {
        return findOne(ClientIP.class, Filters.eq("_id", id.toString()));
    }

    public Flux<ClientIP> loadClientIPsByOwner(UUID ownerId) {
        return find(ClientIP.class, Filters.eq("owner", ownerId.toString()));
    }

    public Flux<ClientIP> loadClientIPsByIP(String ip) {
        return find(ClientIP.class, Filters.eq("ip", ip));
    }

    public Flux<ClientIP> loadClientIpsByIPs(String... ips) {
        return find(ClientIP.class, Filters.in("ip", ips));
    }

    public Flux<ClientIP> loadClientIpsByIPs(long minDate, String... ips) {
        if (minDate == -1) {
            return loadClientIpsByIPs(ips);
        }

        return find(ClientIP.class, Filters.and(
                Filters.in("ip", ips),
                Filters.gte("date", String.valueOf((minDate)))
        ));
    }

    public Flux<ClientIP> loadClientIPsByOwner(long minDate, UUID ownerId) {
        if (minDate == -1) {
            return loadClientIPsByOwner(ownerId);
        }

        return find(ClientIP.class, Filters.and(
                Filters.eq("owner", ownerId.toString()),
                Filters.gte("date", String.valueOf(minDate))
        ));
    }
}