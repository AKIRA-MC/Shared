package fr.akiramc.shared.server.protocol.queue;

import fr.akiramc.shared.protocol.Packet;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class AddPlayerUHCQueuePacket implements Packet {
    private UUID uniqueId;
    private String serverId;
}
