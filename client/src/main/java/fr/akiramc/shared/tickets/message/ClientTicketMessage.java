package fr.akiramc.shared.tickets.message;

import fr.akiramc.shared.tickets.message.attachment.ClientTicketAttachment;
import fr.akiramc.shared.tickets.message.attachment.TicketAttachment;
import fr.akiramc.shared.tickets.message.embed.ClientTicketEmbed;
import fr.akiramc.shared.tickets.message.embed.TicketEmbed;
import fr.akiramc.shared.tickets.user.ClientTicketUser;
import fr.akiramc.shared.util.pomf.Pomf;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.List;

@Getter
@RequiredArgsConstructor
public class ClientTicketMessage implements TicketMessage {
    private final ClientTicketUser author;
    private final String content;
    private final String contentRaw;
    private final long time = System.currentTimeMillis();
    private final List<TicketAttachment> attachments;
    private final List<TicketEmbed> embeds;

    private void transformEmbeds() {
        for (TicketEmbed embed : this.embeds) {
            if (embed.getThumbnail() != null) {
                var thumbnailUrl = embed.getThumbnail();
                var pomfUrl = Pomf.upload(thumbnailUrl.getUrl());
                if (pomfUrl != null) {
                    thumbnailUrl.setUrl(pomfUrl);
                }
            }

            if (embed.getAuthor() != null && embed.getAuthor().getIconUrl() != null) {
                var iconUrl = embed.getAuthor().getIconUrl();
                var pomfUrl = Pomf.upload(iconUrl);
                if (pomfUrl != null) {
                    embed.getAuthor().setIconUrl(pomfUrl);
                }
            }

            if (embed.getVideo() != null && embed.getVideo().getUrl() != null) {
                var videoUrl = embed.getVideo().getUrl();
                var pomfUrl = Pomf.upload(videoUrl);
                if (pomfUrl != null) {
                    embed.getVideo().setUrl(pomfUrl);
                }
            }

            if (embed.getFooter() != null && embed.getFooter().getIconUrl() != null) {
                var iconUrl = embed.getFooter().getIconUrl();
                var pomfUrl = Pomf.upload(iconUrl);
                if (pomfUrl != null) {
                    embed.getFooter().setIconUrl(pomfUrl);
                }
            }

            if (embed.getImage() != null && embed.getImage().getUrl() != null) {
                var imageUrl = embed.getImage().getUrl();
                var pomfUrl = Pomf.upload(imageUrl);
                if (pomfUrl != null) {
                    embed.getImage().setUrl(pomfUrl);
                }
            }
        }
    }
}
