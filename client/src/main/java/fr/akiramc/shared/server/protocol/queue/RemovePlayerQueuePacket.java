package fr.akiramc.shared.server.protocol.queue;

import fr.akiramc.shared.protocol.Packet;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.UUID;

@Getter
@RequiredArgsConstructor
public class RemovePlayerQueuePacket implements Packet {
    private final UUID uniqueId;
    private final String group;
}
