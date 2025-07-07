package fr.akiramc.shared.tickets.collection;

import com.mongodb.client.model.Filters;
import fr.akiramc.shared.ClientAPI;
import fr.akiramc.shared.mongo.MongoCollection;
import fr.akiramc.shared.mongo.MongoHandler;
import fr.akiramc.shared.tickets.ClientTicket;
import reactor.core.publisher.Mono;

import java.util.UUID;

public class TicketsCollection extends MongoCollection {
    public TicketsCollection(MongoHandler mongoHandler) {
        super("tickets", mongoHandler);
    }

    public Mono<ClientTicket> findTicket(UUID id) {
        return findOne(ClientTicket.class, Filters.eq("_id", id.toString()));
    }

    public Mono<?> saveTicket(ClientTicket ticket) {
        return replace(Filters.eq("_id", ticket.getUniqueId().toString()), ticket, true);
    }
}
