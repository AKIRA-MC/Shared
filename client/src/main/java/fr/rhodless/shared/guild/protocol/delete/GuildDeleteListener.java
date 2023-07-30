package fr.rhodless.shared.guild.protocol.delete;

import fr.rhodless.shared.guild.ClientGuildHandler;
import fr.rhodless.shared.protocol.IncomingPacketHandler;
import fr.rhodless.shared.protocol.PacketListener;
import lombok.RequiredArgsConstructor;

import java.util.UUID;

@RequiredArgsConstructor
public class GuildDeleteListener implements PacketListener {
    private final ClientGuildHandler guildHandler;

    @IncomingPacketHandler
    public void onReceive(GuildDeletePacket packet) {
        UUID guildId = packet.getGuildId();

        guildHandler.getLoadedGuildsMap().remove(guildId);
    }
}
