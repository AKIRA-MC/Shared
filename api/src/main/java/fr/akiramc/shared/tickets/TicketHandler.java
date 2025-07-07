package fr.akiramc.shared.tickets;

import java.util.UUID;

public interface TicketHandler {
    Ticket loadTicket(UUID ticketId);

    void saveTicket(Ticket ticket);
}
