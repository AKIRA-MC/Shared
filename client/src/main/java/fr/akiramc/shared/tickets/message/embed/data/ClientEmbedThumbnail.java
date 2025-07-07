package fr.akiramc.shared.tickets.message.embed.data;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class ClientEmbedThumbnail implements EmbedThumbnail {
    private String url;
}