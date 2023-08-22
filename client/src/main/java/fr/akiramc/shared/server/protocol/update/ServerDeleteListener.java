package fr.akiramc.shared.server.protocol.update;

import fr.akiramc.shared.protocol.IncomingPacketHandler;
import fr.akiramc.shared.protocol.PacketListener;
import fr.akiramc.shared.server.ClientServerHandler;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class ServerDeleteListener implements PacketListener {
    private final ClientServerHandler serverHandler;

    @IncomingPacketHandler
    public void onReceive(ServerDeletePacket packet) {
        serverHandler.getServersData().remove(packet.getId());
    }
}
