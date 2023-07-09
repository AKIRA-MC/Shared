package fr.rhodless.shared.rank;

import fr.rhodless.shared.ClientAPI;
import fr.rhodless.shared.profile.modules.rank.ProfileGrant;
import fr.rhodless.shared.profile.modules.ranks.ClientProfileGrant;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;

public class ClientRankHandler implements RankHandler {
    private final ClientAPI clientAPI;

    private final List<Rank> ranks = new ArrayList<>();

    private final ProfileGrant defaultGrant = new ClientProfileGrant("joueur", -1, new UUID(0, 0), "Défaut");

    public ClientRankHandler(ClientAPI clientAPI) {
        this.clientAPI = clientAPI;

        this.refreshRanks();
    }

    @Override
    public Collection<Rank> getRanks() {
        return ranks;
    }

    @Override
    public void refreshRanks() {
        this.ranks.clear();

        clientAPI.getMongoHandler().getRankCollection().findAll(ClientRank.class).subscribe(ranks::add);
    }

    @Override
    public Rank getRank(String id) {
        Rank toReturn = null;

        for (Rank rank : ranks) {
            if (rank.getId().equalsIgnoreCase(id)) {
                toReturn = rank;
                break;
            }
        }

        return toReturn;
    }

    @Override
    public void addRank(Rank rank) {
        this.ranks.add(rank);

        clientAPI.getMongoHandler().getRankCollection().saveRank((ClientRank) rank).subscribe();
    }

    @Override
    public void removeRank(Rank rank) {
        this.ranks.remove(rank);

        clientAPI.getMongoHandler().getRankCollection().deleteRank(rank.getId()).subscribe();
    }

    @Override
    public void updateRank(Rank rank) {
        clientAPI.getMongoHandler().getRankCollection().saveRank((ClientRank) rank).subscribe();
    }

    @Override
    public ProfileGrant getDefaultGrant() {
        return this.defaultGrant;
    }
}
