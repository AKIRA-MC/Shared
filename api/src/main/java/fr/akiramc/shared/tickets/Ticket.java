package fr.akiramc.shared.tickets;

import fr.akiramc.shared.tickets.message.TicketMessage;
import fr.akiramc.shared.tickets.type.TicketType;

import java.util.List;
import java.util.UUID;

public interface Ticket {
    UUID getUniqueId();

    TicketType getType();

    String getHolderId();

    String getChannelId();

    long getCreationTime();

    String getHolderUsername();

    UUID getPlayerId();

    String getPlayerName();

    UUID getPunishmentId();

    List<TicketMessage> getMessages();

    boolean isAiMessages();

    void setAiMessages(boolean aiMessages);
}
