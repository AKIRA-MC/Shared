package fr.akiramc.shared.protocol.impl.disguise;

import fr.akiramc.shared.profile.modules.disguise.ClientProfileDisguise;
import fr.akiramc.shared.profile.modules.disguise.ProfileDisguise;
import fr.akiramc.shared.protocol.Packet;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.UUID;

@Getter
@RequiredArgsConstructor
public class PlayerDisguisePacket implements Packet {
    private final UUID playerId;

    private final String name;
    private final UUID oldUniqueId;
    private final UUID fakeUniqueId;
    private final ClientProfileDisguise profileDisguise;
    private final String textureValue;
    private final String textureSignature;
    private final long firstConnection;
    private final long playTime;
    private final boolean disconnect;

    public PlayerDisguisePacket(UUID playerId, String name, UUID oldUniqueId, UUID fakeUniqueId, ClientProfileDisguise profileDisguise, boolean disconnect) {
        this.playerId = playerId;
        this.name = name;
        this.oldUniqueId = oldUniqueId;
        this.fakeUniqueId = fakeUniqueId;
        this.profileDisguise = profileDisguise;
        this.textureValue = null;
        this.textureSignature = null;
        this.firstConnection = -1;
        this.playTime = -1;
        this.disconnect = disconnect;
    }
}
