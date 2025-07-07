package fr.akiramc.shared.tickets;

import fr.akiramc.shared.ClientAPI;
import fr.akiramc.shared.tickets.collection.TicketsCollection;
import lombok.Getter;

import java.util.UUID;

@Getter
public class ClientTicketHandler implements TicketHandler {
    private final ClientAPI clientAPI;

    private final TicketsCollection collection;

    public ClientTicketHandler(ClientAPI clientAPI) {
        this.clientAPI = clientAPI;

        this.collection = new TicketsCollection(clientAPI.getMongoHandler());
    }

    @Override
    public ClientTicket loadTicket(UUID ticketId) {
        return collection.findTicket(ticketId).block();
    }

    @Override
    public void saveTicket(Ticket ticket) {
        collection.saveTicket((ClientTicket) ticket).subscribe();
    }
}
