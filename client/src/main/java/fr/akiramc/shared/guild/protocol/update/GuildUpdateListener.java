package fr.akiramc.shared.guild.protocol.update;

import fr.akiramc.shared.guild.ClientGuild;
import fr.akiramc.shared.guild.ClientGuildHandler;
import fr.akiramc.shared.protocol.IncomingPacketHandler;
import fr.akiramc.shared.protocol.PacketListener;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class GuildUpdateListener implements PacketListener {
    private final ClientGuildHandler guildHandler;

    @IncomingPacketHandler
    public void onReceive(GuildUpdatePacket packet) {
        ClientGuild clientGuild = packet.getClientGuild();

        if (packet.isForceCache() || guildHandler.getLoadedGuildsMap().containsKey(clientGuild.getId())) {
            guildHandler.getLoadedGuildsMap().put(clientGuild.getId(), clientGuild);
        }
    }
}
