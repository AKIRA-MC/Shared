package fr.akiramc.shared.server.protocol.update;

import fr.akiramc.shared.protocol.IncomingPacketHandler;
import fr.akiramc.shared.protocol.PacketListener;
import fr.akiramc.shared.server.ClientServerData;
import fr.akiramc.shared.server.ClientServerHandler;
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
