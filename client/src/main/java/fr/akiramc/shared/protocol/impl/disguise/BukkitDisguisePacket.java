package fr.akiramc.shared.protocol.impl.disguise;

import fr.akiramc.shared.protocol.Packet;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.UUID;

@Getter
@RequiredArgsConstructor
public class BukkitDisguisePacket implements Packet {
    private final UUID uniqueId;
    private final String name;
}
