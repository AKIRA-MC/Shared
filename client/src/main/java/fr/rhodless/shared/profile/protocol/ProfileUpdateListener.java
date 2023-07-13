package fr.rhodless.shared.profile.protocol;

import fr.rhodless.shared.ClientAPI;
import fr.rhodless.shared.profile.ClientProfile;
import fr.rhodless.shared.profile.ClientProfileHandler;
import fr.rhodless.shared.protocol.IncomingPacketHandler;
import fr.rhodless.shared.protocol.PacketListener;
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
    }
}
