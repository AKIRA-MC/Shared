package fr.rhodless.shared.server.protocol.send;

import fr.rhodless.shared.protocol.Packet;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class SendPlayerPacket implements Packet {
    private UUID uniqueId;
    private String serverName;
}
