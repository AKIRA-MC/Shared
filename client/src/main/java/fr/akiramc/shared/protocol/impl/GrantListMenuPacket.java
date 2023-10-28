package fr.akiramc.shared.protocol.impl;

import fr.akiramc.shared.protocol.Packet;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.UUID;

@Getter
@RequiredArgsConstructor
public class GrantListMenuPacket implements Packet {

    private final UUID playerUniqueId;
    private final String targetName;

}
