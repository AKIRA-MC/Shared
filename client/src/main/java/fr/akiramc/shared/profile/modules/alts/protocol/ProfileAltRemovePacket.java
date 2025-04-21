package fr.akiramc.shared.profile.modules.alts.protocol;

import fr.akiramc.shared.profile.modules.alts.ClientAlt;
import fr.akiramc.shared.protocol.Packet;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.UUID;

@Getter
@RequiredArgsConstructor
public class ProfileAltRemovePacket implements Packet {
    private final UUID uniqueId;
    private final UUID altUniqueId;
}
