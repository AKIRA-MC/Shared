package fr.akiramc.shared.tickets.message.embed.data;

import com.google.gson.annotations.SerializedName;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class ClientEmbedAuthor implements EmbedAuthor {
    private final String name;
    private final String url;
    @SerializedName("icon_url")
    private String iconUrl;
}