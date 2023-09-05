package fr.akiramc.shared.protocol.packets.discord;

import fr.akiramc.shared.protocol.Packet;

import java.awt.*;
import java.util.List;

public class DiscordMessagePacket implements Packet {
    private final Channel channel;

    private final String title;
    private final String description;
    private final String thumbnail;
    private final List<Field> fields;
    private final int color;

    public DiscordMessagePacket(Channel channel, String title, String description, String thumbnail, List<Field> fields, Color color) {
        this.channel = channel;
        this.title = title;
        this.description = description;
        this.thumbnail = thumbnail;
        this.fields = fields;
        this.color = color.getRGB();
    }

    public Channel getChannel() {
        return channel;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getThumbnail() {
        return thumbnail;
    }

    public List<Field> getFields() {
        return fields;
    }

    public int getColor() {
        return color;
    }
}
