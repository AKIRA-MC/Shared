package fr.akiramc.shared.rank;

import fr.akiramc.shared.ClientAPI;
import fr.akiramc.shared.profile.modules.rank.ClientProfileGrant;
import fr.akiramc.shared.profile.modules.rank.ProfileGrant;
import fr.akiramc.shared.rank.protocol.RankPacketListener;
import fr.akiramc.shared.rank.protocol.RankRemovePacket;
import fr.akiramc.shared.rank.protocol.RankUpdatePacket;
import lombok.Getter;

import java.util.*;

public class ClientRankHandler implements RankHandler {
    private final ClientAPI clientAPI;

    @Getter
    private final Map<String, Rank> rankMap = new HashMap<>();

    private final ProfileGrant defaultGrant = new ClientProfileGrant("joueur", -1, new UUID(0, 0), "Défaut");

    public ClientRankHandler(ClientAPI clientAPI) {
        this.clientAPI = clientAPI;

        RankPacketListener rankPacketListener = new RankPacketListener(this);
        this.clientAPI.getProtocolHandler().registerAdapter(RankUpdatePacket.class, rankPacketListener);
        this.clientAPI.getProtocolHandler().registerAdapter(RankRemovePacket.class, rankPacketListener);

        this.refreshRanks();
    }

    @Override
    public Collection<Rank> getRanks() {
        return Collections.unmodifiableCollection(rankMap.values());
    }

    @Override
    public void refreshRanks() {
        this.rankMap.clear();

        clientAPI.getMongoHandler().getRankCollection().findAll(ClientRank.class).subscribe(rank -> {
            this.rankMap.put(rank.getId(), rank);

            this.clientAPI.getProtocolHandler().sendPacket(new RankUpdatePacket(rank));
        });
    }

    @Override
    public Rank getRank(String id) {
        return this.rankMap.get(id);
    }

    @Override
    public void addRank(Rank rank) {
        this.rankMap.put(rank.getId(), rank);

        clientAPI.getMongoHandler().getRankCollection().saveRank((ClientRank) rank).subscribe();
        clientAPI.getProtocolHandler().sendPacket(new RankUpdatePacket((ClientRank) rank));
    }

    @Override
    public void removeRank(Rank rank) {
        this.rankMap.remove(rank.getId());

        clientAPI.getMongoHandler().getRankCollection().deleteRank(rank.getId()).subscribe();
        clientAPI.getProtocolHandler().sendPacket(new RankRemovePacket(rank.getId()));
    }

    @Override
    public void updateRank(Rank rank) {
        clientAPI.getMongoHandler().getRankCollection().saveRank((ClientRank) rank).subscribe();

        clientAPI.getProtocolHandler().sendPacket(new RankUpdatePacket((ClientRank) rank));
    }

    @Override
    public ProfileGrant getDefaultGrant() {
        return this.defaultGrant;
    }
}
