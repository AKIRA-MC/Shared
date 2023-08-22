package fr.akiramc.shared.server.protocol.queue;

import fr.akiramc.shared.protocol.Packet;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class QueueCreatePacket implements Packet {
    private String serverId;
}
