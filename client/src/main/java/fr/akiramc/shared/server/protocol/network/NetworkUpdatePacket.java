package fr.akiramc.shared.server.protocol.network;

import fr.akiramc.shared.protocol.Packet;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Map;
import java.util.UUID;

@Getter
@RequiredArgsConstructor
public class NetworkUpdatePacket implements Packet {
    private final Map<UUID, String> networkPlayers;
}
