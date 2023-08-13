package fr.rhodless.shared.server.protocol.queue;

import fr.rhodless.shared.protocol.Packet;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class QueueCreatePacket implements Packet {
    private String serverId;
}
