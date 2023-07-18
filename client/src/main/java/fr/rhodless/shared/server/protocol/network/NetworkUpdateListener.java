package fr.rhodless.shared.server.protocol.network;

import fr.rhodless.shared.ClientAPI;
import fr.rhodless.shared.protocol.IncomingPacketHandler;
import fr.rhodless.shared.protocol.PacketListener;
import fr.rhodless.shared.server.ClientServerHandler;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class NetworkUpdateListener implements PacketListener {
    private final ClientServerHandler serverHandler;

    @IncomingPacketHandler
    public void onReceive(NetworkUpdatePacket packet) {
        serverHandler.getNetworkPlayers().clear();
        serverHandler.getNetworkPlayers().putAll(packet.getNetworkPlayers());
    }
}
