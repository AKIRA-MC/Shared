package fr.akiramc.shared.screenshare.protocol;

import fr.akiramc.shared.protocol.IncomingPacketHandler;
import fr.akiramc.shared.protocol.PacketListener;
import fr.akiramc.shared.screenshare.ClientScreenShare;
import fr.akiramc.shared.screenshare.ClientScreenShareHandler;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class ScreenShareListener implements PacketListener {
    private final ClientScreenShareHandler screenShareHandler;

    @IncomingPacketHandler
    public void onAdd(ScreenShareAddPacket packet) {
        ClientScreenShare screenShare = packet.getScreenShare();

        if (screenShareHandler.getScreenSharesMap().containsKey(screenShare.getPlayer())) {
            return;
        }

        screenShareHandler.getScreenSharesMap().put(screenShare.getPlayer(), screenShare);
    }

    @IncomingPacketHandler
    public void onRemove(ScreenShareRemovePacket packet) {
        ClientScreenShare screenShare = packet.getScreenShare();

        if (!screenShareHandler.getScreenSharesMap().containsKey(screenShare.getPlayer())) {
            return;
        }

        screenShareHandler.getScreenSharesMap().remove(screenShare.getPlayer());
    }
}
