package fr.akiramc.shared.tickets.message.attachment;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public class ClientTicketAttachment implements TicketAttachment {
    private final String name;
    private final String url;

    private final String description;
    private final String type;

    private final int width;
    private final int height;
}
