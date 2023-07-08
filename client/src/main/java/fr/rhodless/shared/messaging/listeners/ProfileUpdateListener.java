package fr.rhodless.shared.messaging.listeners;

import fr.rhodless.shared.ClientAPI;
import fr.rhodless.shared.messaging.packets.ProfileUpdatePacket;
import fr.rhodless.shared.profile.ClientProfileHandler;
import fr.rhodless.shared.rabbitmq.PacketListener;

import java.util.UUID;

public class ProfileUpdateListener extends PacketListener<ProfileUpdatePacket> {
    public ProfileUpdateListener() {
        super(ProfileUpdatePacket.class);
    }

    @Override
    public void onReceive(ProfileUpdatePacket packet) {
        UUID uuid = packet.getUuid();

        ClientProfileHandler clientProfileHandler = ClientAPI.getInstance().getProfileHandler();
        if (clientProfileHandler.getOnlineProfilesMap().containsKey(uuid)) {
            // load the profile, once its loaded, replace the original one by the new one
            clientProfileHandler.loadProfile(uuid).whenLoaded(profile -> clientProfileHandler.getOnlineProfilesMap().replace(uuid, profile));
        }
    }
}
