package fr.akiramc.shared.server.protocol.update.listener;

import fr.akiramc.shared.ClientAPI;
import fr.akiramc.shared.protocol.IncomingPacketHandler;
import fr.akiramc.shared.protocol.PacketListener;
import fr.akiramc.shared.server.ClientServerData;
import fr.akiramc.shared.server.ClientServerHandler;
import fr.akiramc.shared.server.ServerData;
import fr.akiramc.shared.server.event.list.*;
import fr.akiramc.shared.server.protocol.update.packet.*;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class ServerListener implements PacketListener {
    private final ClientAPI clientAPI;
    private final ClientServerHandler serverHandler;

    @IncomingPacketHandler
    public void onReceive(ServerUpdatePacket packet) {
        ClientServerData serverData = packet.getServerData();

        serverHandler.addServer(serverData);
        clientAPI.getEventHandler().callEvent(new ServerUpdateEvent(serverData));
    }

    @IncomingPacketHandler
    public void onReceive(ServerDeletePacket packet) {
        ServerData serverData = packet.getServerData();
        serverHandler.getServersData().remove(serverData.getId());

        clientAPI.getEventHandler().callEvent(new ServerDeleteEvent(serverData));
    }

    @IncomingPacketHandler
    public void onReceive(ServerCreatePacket packet) {
        ClientServerData serverData = packet.getServerData();

        clientAPI.getEventHandler().callEvent(new ServerCreateEvent(serverData));
    }
}
