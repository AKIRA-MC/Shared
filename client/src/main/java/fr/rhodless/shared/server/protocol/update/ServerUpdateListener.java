package fr.rhodless.shared.server.protocol.update;

import fr.rhodless.shared.protocol.IncomingPacketHandler;
import fr.rhodless.shared.protocol.PacketListener;
import fr.rhodless.shared.server.ClientServerData;
import fr.rhodless.shared.server.ClientServerHandler;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class ServerUpdateListener implements PacketListener {
    private final ClientServerHandler serverHandler;

    @IncomingPacketHandler
    public void onReceive(ServerUpdatePacket packet) {
        ClientServerData serverData = packet.getServerData();

        serverHandler.addServer(serverData);
    }
}
