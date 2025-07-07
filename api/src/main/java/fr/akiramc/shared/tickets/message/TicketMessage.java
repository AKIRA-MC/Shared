package fr.akiramc.shared.tickets.message;

import fr.akiramc.shared.tickets.message.attachment.TicketAttachment;
import fr.akiramc.shared.tickets.user.TicketUser;

import java.util.List;

public interface TicketMessage {
    TicketUser getAuthor();

    String getContent();

    String getContentRaw();

    long getTime();

    List<TicketAttachment> getAttachments();
}
