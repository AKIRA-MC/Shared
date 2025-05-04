package fr.akiramc.shared.punishment.protocol.packet;

import fr.akiramc.shared.protocol.Packet;
import fr.akiramc.shared.punishment.ClientPunishment;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public class PunishmentRemovePacket implements Packet {
    private final ClientPunishment punishment;
}
