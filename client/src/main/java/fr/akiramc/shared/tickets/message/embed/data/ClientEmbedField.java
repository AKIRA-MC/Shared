package fr.akiramc.shared.tickets.message.embed.data;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public class ClientEmbedField implements EmbedField {
    private final String name;
    private final String value;
    private final boolean inline;
}