package fr.akiramc.shared.server.protocol.queue;

import fr.akiramc.shared.protocol.Packet;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class CreateUHCQueuePacket implements Packet {
    private String modeId;
    private String serverId;
}
