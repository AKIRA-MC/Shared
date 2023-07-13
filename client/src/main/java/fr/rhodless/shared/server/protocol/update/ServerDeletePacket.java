package fr.rhodless.shared.server.protocol.update;

import fr.rhodless.shared.protocol.Packet;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public class ServerDeletePacket implements Packet {
    private final String id;
}
