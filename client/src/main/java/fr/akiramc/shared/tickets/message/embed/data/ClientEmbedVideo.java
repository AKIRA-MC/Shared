package fr.akiramc.shared.tickets.message.embed.data;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class ClientEmbedVideo implements EmbedVideo {
    private String url;
}