package fr.rhodless.shared.messaging.listeners;

import fr.rhodless.shared.ClientAPI;
import fr.rhodless.shared.messaging.packets.ProfileUpdatePacket;
import fr.rhodless.shared.profile.ClientProfile;
import fr.rhodless.shared.profile.ClientProfileHandler;
import fr.rhodless.shared.protocol.PacketListener;

public class ProfileUpdateListener extends PacketListener<ProfileUpdatePacket> {
    public ProfileUpdateListener() {
        super(ProfileUpdatePacket.class);
    }

    @Override
    public void onReceive(ProfileUpdatePacket packet) {
        ClientProfile clientProfile = packet.getClientProfile();

        ClientProfileHandler clientProfileHandler = ClientAPI.getInstance().getProfileHandler();
        if (clientProfileHandler.getOnlineProfilesMap().containsKey(clientProfile.getUniqueId())) {
            // load the profile, once its loaded, replace the original one by the new one
            clientProfileHandler.getOnlineProfilesMap().put(clientProfile.getUniqueId(), clientProfile);
        }
    }
}
