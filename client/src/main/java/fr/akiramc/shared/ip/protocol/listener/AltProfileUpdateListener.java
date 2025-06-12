package fr.akiramc.shared.ip.protocol.listener;

import fr.akiramc.shared.ip.ClientIPHandler;
import fr.akiramc.shared.ip.profile.ClientAltProfile;
import fr.akiramc.shared.ip.protocol.packet.AltProfileUpdatePacket;
import fr.akiramc.shared.protocol.IncomingPacketHandler;
import fr.akiramc.shared.protocol.PacketListener;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;

@RequiredArgsConstructor
public class AltProfileUpdateListener implements PacketListener {
    private final ClientIPHandler ipHandler;

    @SneakyThrows
    @IncomingPacketHandler
    public void onReceive(AltProfileUpdatePacket packet) {
        ClientAltProfile clientProfile = packet.getClientProfile();

        if (ipHandler.getOnlineAltProfiles().containsKey(clientProfile.getUniqueId())) {
            ipHandler.getOnlineAltProfiles().put(clientProfile.getUniqueId(), clientProfile);
        }
        ipHandler.getAltProfilesCache().put(clientProfile.getUniqueId(), clientProfile);
    }
}
