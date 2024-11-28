package fr.akiramc.shared.rank.protocol;

import fr.akiramc.shared.protocol.Packet;
import fr.akiramc.shared.rank.ClientRank;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public class RankRemovePacket implements Packet {
    private final String id;
}
