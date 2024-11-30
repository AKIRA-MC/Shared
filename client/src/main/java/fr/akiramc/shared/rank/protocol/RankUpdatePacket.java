package fr.akiramc.shared.rank.protocol;

import fr.akiramc.shared.protocol.Packet;
import fr.akiramc.shared.rank.ClientRank;
import fr.akiramc.shared.rank.Rank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public class RankUpdatePacket implements Packet {
    private final ClientRank rank;
}
