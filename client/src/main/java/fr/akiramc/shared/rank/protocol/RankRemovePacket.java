package fr.akiramc.shared.rank.protocol;

import fr.akiramc.shared.protocol.Packet;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public class RankRemovePacket implements Packet {
    private final String id;
}
