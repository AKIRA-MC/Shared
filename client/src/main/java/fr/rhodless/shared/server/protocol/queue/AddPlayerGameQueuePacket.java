package fr.rhodless.shared.server.protocol.queue;

import fr.rhodless.shared.protocol.Packet;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class AddPlayerGameQueuePacket implements Packet {
    private UUID uniqueId;
    private String group;
}
