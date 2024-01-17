package fr.akiramc.shared.protocol.impl.staff;

import fr.akiramc.shared.protocol.Packet;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
@AllArgsConstructor
public class StaffBroadcastPacket implements Packet {
    private final int weight;
    private final String message;
    private String command;
    private String hoverMessage;
}
