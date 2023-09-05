package fr.akiramc.shared.protocol.packets.link;

import fr.akiramc.shared.protocol.Packet;

import java.util.UUID;

public class ProfileLinkPacket implements Packet {
    private final UUID playerId;
    private final String discordId;
    private final String discordTag;

    public ProfileLinkPacket(UUID playerId, String discordId, String discordTag) {
        this.playerId = playerId;
        this.discordId = discordId;
        this.discordTag = discordTag;
    }

    public UUID getPlayerId() {
        return playerId;
    }

    public String getDiscordId() {
        return discordId;
    }

    public String getDiscordTag() {
        return discordTag;
    }
}
