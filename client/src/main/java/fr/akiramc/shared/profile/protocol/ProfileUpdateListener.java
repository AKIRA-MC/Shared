package fr.akiramc.shared.profile.protocol;

import fr.akiramc.shared.profile.ClientProfile;
import fr.akiramc.shared.profile.ClientProfileHandler;
import fr.akiramc.shared.protocol.IncomingPacketHandler;
import fr.akiramc.shared.protocol.PacketListener;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;

@RequiredArgsConstructor
public class ProfileUpdateListener implements PacketListener {
    private final ClientProfileHandler profileHandler;

    @SneakyThrows
    @IncomingPacketHandler
    public void onReceive(ProfileUpdatePacket packet) {
        ClientProfile clientProfile = packet.getClientProfile();

        if (profileHandler.getOnlineProfilesMap().containsKey(clientProfile.getUniqueId())) {
            profileHandler.getOnlineProfilesMap().put(clientProfile.getUniqueId(), clientProfile);
        }
        profileHandler.getPlayersCache().put(clientProfile.getUniqueId(), clientProfile);
    }
}
