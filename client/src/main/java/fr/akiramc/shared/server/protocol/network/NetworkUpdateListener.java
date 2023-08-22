package fr.akiramc.shared.server.protocol.network;

import fr.akiramc.shared.protocol.IncomingPacketHandler;
import fr.akiramc.shared.protocol.PacketListener;
import fr.akiramc.shared.server.ClientServerHandler;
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
