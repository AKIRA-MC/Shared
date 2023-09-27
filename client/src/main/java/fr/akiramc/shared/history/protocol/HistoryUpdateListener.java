package fr.akiramc.shared.history.protocol;

import fr.akiramc.shared.history.ClientHistory;
import fr.akiramc.shared.history.ClientHistoryHandler;
import fr.akiramc.shared.protocol.IncomingPacketHandler;
import fr.akiramc.shared.protocol.PacketListener;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class HistoryUpdateListener implements PacketListener {

    private final ClientHistoryHandler clientHistoryHandler;

    @IncomingPacketHandler
    public void onReceive(HistoryUpdatePacket packet) {
        ClientHistory clientHistory = packet.getClientHistory();

        if (clientHistoryHandler.getLoadedHistoryMap().containsKey(clientHistory.getId())) {
            clientHistoryHandler.getLoadedHistoryMap().put(clientHistory.getId(), clientHistory);
        }
    }

}
