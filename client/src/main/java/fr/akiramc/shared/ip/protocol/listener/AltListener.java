package fr.akiramc.shared.ip.protocol.listener;

import fr.akiramc.shared.ClientAPI;
import fr.akiramc.shared.ip.alt.event.AltEvent;
import fr.akiramc.shared.ip.protocol.packet.ProfileAltAddPacket;
import fr.akiramc.shared.ip.protocol.packet.ProfileAltRemovePacket;
import fr.akiramc.shared.protocol.IncomingPacketHandler;
import fr.akiramc.shared.protocol.PacketListener;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class AltListener implements PacketListener {
    private final ClientAPI clientAPI;

    @IncomingPacketHandler
    public void onProfileAltAddPacket(ProfileAltAddPacket packet) {
        clientAPI.getEventHandler().callEvent(new AltEvent(packet.getUniqueId(), packet.getAltUniqueId(), AltEvent.Result.ADD));
    }

    @IncomingPacketHandler
    public void onProfileAltRemovePacket(ProfileAltRemovePacket packet) {
        clientAPI.getEventHandler().callEvent(new AltEvent(packet.getUniqueId(), packet.getAltUniqueId(), AltEvent.Result.REMOVE));
    }
}
