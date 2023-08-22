package fr.akiramc.shared.guild.protocol.delete;

import fr.akiramc.shared.protocol.IncomingPacketHandler;
import fr.akiramc.shared.protocol.PacketListener;
import fr.akiramc.shared.guild.ClientGuildHandler;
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
