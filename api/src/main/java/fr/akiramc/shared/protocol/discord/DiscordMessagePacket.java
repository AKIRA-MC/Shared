package fr.akiramc.shared.protocol.discord;

import fr.akiramc.shared.protocol.Packet;

import java.awt.*;
import java.util.List;

/**
 * Packet for sending a message to discord
 */
public class DiscordMessagePacket implements Packet {
    private final Channel channel;

    private final String messageContent;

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
        this.messageContent = null;
        this.channel = channel;
        this.title = title;
        this.description = description;
        this.thumbnail = thumbnail;
        this.fields = fields;
        this.color = color.getRGB();
    }

    public DiscordMessagePacket(Channel channel, String messageContent) {
        this.channel = channel;
        this.messageContent = messageContent;

        this.title = null;
        this.description = null;
        this.thumbnail = null;
        this.fields = null;
        this.color = 0;
    }

    public String getMessageContent() {
        return messageContent;
    }

    /**
     * Returns the channel to send the message to
     *
     * @return The channel to send the message to
     */
    public Channel getChannel() {
        return channel;
    }

    /**
     * Returns the title of the message
     *
     * @return The title of the message
     */
    public String getTitle() {
        return title;
    }

    /**
     * Returns the description of the message
     *
     * @return The description of the message
     */
    public String getDescription() {
        return description;
    }

    /**
     * Returns the thumbnail of the message
     *
     * @return The thumbnail of the message
     */
    public String getThumbnail() {
        return thumbnail;
    }

    /**
     * Returns the fields of the message
     *
     * @return The fields of the message
     */
    public List<Field> getFields() {
        return fields;
    }

    /**
     * Returns the color of the message
     *
     * @return The color of the message
     */
    public int getColor() {
        return color;
    }
}
