package fr.akiramc.shared.guild.protocol.update;

import fr.akiramc.shared.guild.ClientGuild;
import fr.akiramc.shared.protocol.Packet;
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
