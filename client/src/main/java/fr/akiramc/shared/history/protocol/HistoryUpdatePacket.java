package fr.akiramc.shared.history.protocol;

import fr.akiramc.shared.history.ClientHistory;
import fr.akiramc.shared.protocol.Packet;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public class HistoryUpdatePacket implements Packet {

    private final ClientHistory clientHistory;

}
