package fr.rhodless.shared.guild.protocol.delete;

import fr.rhodless.shared.protocol.Packet;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.UUID;

@Getter
@RequiredArgsConstructor
public class GuildDeletePacket implements Packet {
    private final UUID guildId;
}
