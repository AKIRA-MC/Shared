package fr.akiramc.shared.protocol.impl.disguise;

import fr.akiramc.shared.profile.ClientProfile;
import fr.akiramc.shared.profile.ClientProfileHandler;
import fr.akiramc.shared.protocol.IncomingPacketHandler;
import fr.akiramc.shared.protocol.PacketListener;
import lombok.RequiredArgsConstructor;

import java.util.UUID;

@RequiredArgsConstructor
public class PlayerDisguiseListener implements PacketListener {
    private final ClientProfileHandler profileHandler;

    @IncomingPacketHandler
    public void onReceive(PlayerDisguisePacket packet) {
        if (packet.getTextureValue() == null) {
            String name = packet.getName();
            UUID uniqueId = packet.getFakeUniqueId();

            profileHandler.getDisguiseFakeProfiles().remove(name.toLowerCase());
            profileHandler.getDisguiseFakeProfilesUniqueId().remove(uniqueId);
            return;
        }

        ClientProfile fakeProfile = new ClientProfile(packet.getFakeUniqueId(), packet.getName());
        fakeProfile.setFirstSeen(packet.getFirstConnection());
        fakeProfile.setLastSeen(System.currentTimeMillis() - (24 * 1210));
        fakeProfile.setPlayTime(packet.getPlayTime());
        fakeProfile.setTextureValue(packet.getTextureValue());
        fakeProfile.setTextureSignature(packet.getTextureSignature());

        profileHandler.getDisguiseFakeProfiles().put(fakeProfile.getName().toLowerCase(), fakeProfile);
        profileHandler.getDisguiseFakeProfilesUniqueId().put(fakeProfile.getUniqueId(), fakeProfile);
        profileHandler.getDisguiseToRealProfile().put(fakeProfile.getUniqueId(), packet.getPlayerId());
    }
}
