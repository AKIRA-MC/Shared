package fr.rhodless.shared.server.protocol.update;

import fr.rhodless.shared.ClientAPI;
import fr.rhodless.shared.protocol.IncomingPacketHandler;
import fr.rhodless.shared.protocol.PacketListener;
import fr.rhodless.shared.server.ClientServerHandler;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class ServerDeleteListener implements PacketListener {
    private final ClientServerHandler serverHandler;

    @IncomingPacketHandler
    public void onReceive(ServerDeletePacket packet) {
        serverHandler.getServersData().remove(packet.getId());
    }
}
