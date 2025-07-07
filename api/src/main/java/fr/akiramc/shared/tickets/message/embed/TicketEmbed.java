package fr.akiramc.shared.tickets.message.embed;

import fr.akiramc.shared.tickets.message.embed.data.*;

import java.util.List;

public interface TicketEmbed {
    String getUrl();

    String getTitle();

    String getDescription();

    String getTimestamp();

    Integer getColor();

    EmbedThumbnail getThumbnail();

    EmbedProvider getProvider();

    EmbedAuthor getAuthor();

    EmbedVideo getVideo();

    EmbedFooter getFooter();

    EmbedImage getImage();

    List<EmbedField> getFields();
}
