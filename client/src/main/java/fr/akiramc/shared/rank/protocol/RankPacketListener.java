package fr.akiramc.shared.rank.protocol;

import fr.akiramc.shared.protocol.IncomingPacketHandler;
import fr.akiramc.shared.protocol.PacketListener;
import fr.akiramc.shared.rank.ClientRank;
import fr.akiramc.shared.rank.ClientRankHandler;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class RankPacketListener implements PacketListener {
    private final ClientRankHandler clientRankHandler;

    @IncomingPacketHandler
    public void onUpdate(RankUpdatePacket packet) {
        ClientRank rank = packet.getRank();
        clientRankHandler.getRankMap().put(rank.getId(), rank);

        System.out.println("Rank updated: " + rank.getId());
    }

    @IncomingPacketHandler
    public void onRemove(RankRemovePacket packet) {
        clientRankHandler.getRankMap().remove(packet.getId());

        System.out.println("Rank removed: " + packet.getId());
    }
}
