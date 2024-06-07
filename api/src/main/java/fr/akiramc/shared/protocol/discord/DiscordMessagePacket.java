package fr.akiramc.shared.protocol.discord;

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

    /**
     * @param channel     The channel to send the message to
     * @param title       The title of the message
     * @param description The description of the message
     * @param thumbnail   The thumbnail of the message
     * @param fields      The fields of the message
     * @param color       The color of the message
     */
    public DiscordMessagePacket(Channel channel, String title, String description, String thumbnail, List<Field> fields, Color color) {
        this.channel = channel;
        this.title = title;
        this.description = description;
        this.thumbnail = thumbnail;
        this.fields = fields;
        this.color = color.getRGB();
    }

    /**
     * @return The channel to send the message to
     */
    public Channel getChannel() {
        return channel;
    }

    /**
     * @return The title of the message
     */
    public String getTitle() {
        return title;
    }

    /**
     * @return The description of the message
     */
    public String getDescription() {
        return description;
    }

    /**
     * @return The thumbnail of the message
     */
    public String getThumbnail() {
        return thumbnail;
    }

    /**
     * @return The fields of the message
     */
    public List<Field> getFields() {
        return fields;
    }

    /**
     * @return The color of the message
     */
    public int getColor() {
        return color;
    }
}
