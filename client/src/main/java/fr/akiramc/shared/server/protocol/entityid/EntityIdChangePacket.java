package fr.akiramc.shared.server.protocol.entityid;

import fr.akiramc.shared.protocol.Packet;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public class EntityIdChangePacket implements Packet {
    private final int serverPort;
    private final int newId;
}
