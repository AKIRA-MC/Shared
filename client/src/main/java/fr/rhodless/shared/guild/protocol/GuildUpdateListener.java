package fr.rhodless.shared.guild.protocol;

import fr.rhodless.shared.ClientAPI;
import fr.rhodless.shared.guild.ClientGuild;
import fr.rhodless.shared.guild.ClientGuildHandler;
import fr.rhodless.shared.guild.GuildHandler;
import fr.rhodless.shared.protocol.IncomingPacketHandler;
import fr.rhodless.shared.protocol.PacketListener;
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
