package fr.akiramc.shared.rank;

import fr.akiramc.shared.profile.modules.rank.ProfileGrant;

import java.util.Collection;

public interface RankHandler {
    Collection<Rank> getRanks();

    void refreshRanks();

    Rank getRank(String id);

    void addRank(Rank rank);

    void removeRank(Rank rank);

    void updateRank(Rank rank);

    ProfileGrant getDefaultGrant();
}
