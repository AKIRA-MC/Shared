package fr.rhodless.shared.protocol.impl;

import fr.rhodless.shared.protocol.Packet;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.UUID;

@Getter
@RequiredArgsConstructor
public class FriendListMenuPacket implements Packet {
    private final UUID uniqueId;
    private final boolean requests;
}
