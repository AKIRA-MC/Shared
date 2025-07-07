package fr.akiramc.shared.tickets.message.attachment;

public interface TicketAttachment {
    String getName();

    String getUrl();

    String getDescription();

    String getType();

    int getWidth();

    int getHeight();
}