package fr.akiramc.shared.tickets.message.embed;

import fr.akiramc.shared.tickets.message.embed.data.*;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.List;

@Getter
@RequiredArgsConstructor
public class ClientTicketEmbed implements TicketEmbed{
    private final String url;
    private final String title;
    private final String description;
    private final String timestamp;
    private final Integer color;

    private final ClientEmbedThumbnail thumbnail;
    private final ClientEmbedProvider provider;
    private final ClientEmbedAuthor author;
    private final ClientEmbedVideo video;
    private final ClientEmbedFooter footer;
    private final ClientEmbedImage image;
    private final List<EmbedField> fields;
}
