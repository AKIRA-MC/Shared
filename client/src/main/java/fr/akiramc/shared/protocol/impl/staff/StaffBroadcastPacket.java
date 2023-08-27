package fr.akiramc.shared.protocol.impl.staff;

import fr.akiramc.shared.protocol.Packet;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public class StaffBroadcastPacket implements Packet {
    private final int weight;
    private final String message;
}
