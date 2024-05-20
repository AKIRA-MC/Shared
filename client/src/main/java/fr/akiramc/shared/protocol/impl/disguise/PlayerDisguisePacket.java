package fr.akiramc.shared.protocol.impl.disguise;

import fr.akiramc.shared.protocol.Packet;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.UUID;

@Getter
@RequiredArgsConstructor
public class PlayerDisguisePacket implements Packet {
    private final UUID playerId;

    private final String name;
    private final UUID fakeUniqueId;
    private final String textureValue;
    private final String textureSignature;
    private final long firstConnection;
    private final long playTime;

    public PlayerDisguisePacket(UUID playerId, String name, UUID fakeUniqueId) {
        this.playerId = playerId;
        this.name = name;
        this.fakeUniqueId = fakeUniqueId;
        this.textureValue = null;
        this.textureSignature = null;
        this.firstConnection = -1;
        this.playTime = -1;
    }
}
