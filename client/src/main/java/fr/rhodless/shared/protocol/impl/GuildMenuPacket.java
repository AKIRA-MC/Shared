package fr.rhodless.shared.protocol.impl;

import fr.rhodless.shared.guild.ClientGuild;
import fr.rhodless.shared.protocol.Packet;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.UUID;

@Getter
@RequiredArgsConstructor
public class GuildMenuPacket implements Packet {
    private final UUID playerUniqueId;
    private final ClientGuild clientGuild;
}
