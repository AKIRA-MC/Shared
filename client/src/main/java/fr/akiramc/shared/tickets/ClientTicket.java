package fr.akiramc.shared.tickets;

import fr.akiramc.shared.tickets.message.TicketMessage;
import fr.akiramc.shared.tickets.type.TicketType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@RequiredArgsConstructor
public class ClientTicket implements Ticket {
    private final UUID uniqueId = UUID.randomUUID();
    private final TicketType type;
    private final String holderId;
    private final String channelId;
    private final long creationTime = System.currentTimeMillis();
    private final String holderUsername;

    private final UUID playerId;

    private final String playerName;

    private final UUID punishmentId;

    private final List<TicketMessage> messages = new ArrayList<>();

    private boolean aiMessages;
}
