package fr.akiramc.shared.ip.protocol.packet;

import fr.akiramc.shared.protocol.Packet;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.UUID;

@Getter
@RequiredArgsConstructor
public class ProfileAltAddPacket implements Packet {
    private final UUID uniqueId;
    private final UUID altUniqueId;
}
