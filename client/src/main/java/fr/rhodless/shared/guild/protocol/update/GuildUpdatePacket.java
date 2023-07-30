package fr.rhodless.shared.guild.protocol.update;

import fr.rhodless.shared.guild.ClientGuild;
import fr.rhodless.shared.protocol.Packet;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public class GuildUpdatePacket implements Packet {
    private final ClientGuild clientGuild;
    private final boolean forceCache;

    public GuildUpdatePacket(ClientGuild clientGuild) {
        this.clientGuild = clientGuild;
        this.forceCache = false;
    }
}
