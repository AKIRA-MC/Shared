package fr.akiramc.shared.server.protocol.entityid;

import fr.akiramc.shared.protocol.IncomingPacketHandler;
import fr.akiramc.shared.protocol.PacketListener;
import fr.akiramc.shared.server.ClientServerHandler;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class EntityIdChangeListener implements PacketListener {
    private final ClientServerHandler serverHandler;

    @IncomingPacketHandler
    public void onPacket(EntityIdChangePacket packet) {
        if (serverHandler.getPort() == packet.getServerPort()) {
            return;
        }

        int entityId = packet.getNewId();
        serverHandler.setCurrentPictureEntityId(entityId);
    }
}
