package fr.rhodless.shared.server.protocol.queue;

import fr.rhodless.shared.protocol.Packet;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

import java.util.UUID;

@Getter
@RequiredArgsConstructor
public class RemovePlayerQueuePacket implements Packet {
    private final UUID uniqueId;
    private final String group;
}
