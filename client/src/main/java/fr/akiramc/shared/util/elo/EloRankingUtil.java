package fr.akiramc.shared.util.elo;

import fr.akiramc.shared.API;
import fr.akiramc.shared.ClientAPI;
import lombok.Getter;
import org.redisson.api.RScoredSortedSet;

import java.util.*;
import java.util.logging.Level;

public class EloRankingUtil {
    private static final int DEFAULT_CACHE_SIZE = 5000;

    private final String rankingKey;

    private final RScoredSortedSet<String> rankingSet;

    private final List<RankingData> localTopRankings = new ArrayList<>();

    private final Map<UUID, Integer> localRankingCache = new HashMap<>();

    public EloRankingUtil(String name) {
        this.rankingKey = "global:eloranking:" + name;
        this.rankingSet = ClientAPI.getInstance().getProtocolHandler().getClient().getScoredSortedSet(rankingKey);
        this.refreshLocalCaches();
    }

    public void refreshLocalCaches() {
        refreshLocalCaches(DEFAULT_CACHE_SIZE);
    }

    public synchronized void refreshLocalCaches(int cacheSize) {
        try {
            Collection<String> topUuids = rankingSet.valueRangeReversed(0, cacheSize - 1);

            if (topUuids != null && !topUuids.isEmpty()) {
                List<RankingData> newTopRankings = new ArrayList<>();
                Map<UUID, Integer> newRankingCache = new HashMap<>();
                int position = 1;

                for (String uuidStr : topUuids) {
                    Double score = rankingSet.getScore(uuidStr);

                    if (score != null) {
                        UUID uniqueId = UUID.fromString(uuidStr);
                        int elo = score.intValue();

                        newTopRankings.add(new RankingData(uniqueId, elo));
                        newRankingCache.put(uniqueId, position);
                        position++;
                    }
                }

                localTopRankings.clear();
                localTopRankings.addAll(newTopRankings);

                localRankingCache.clear();
                localRankingCache.putAll(newRankingCache);
            }
        } catch (Exception e) {
            API.getLogger().log(Level.SEVERE, e, () -> "Error refreshing local caches for " + rankingKey);
        }
    }

    public synchronized RankingData getRankingData(int ranking) {
        if (ranking <= 0 || ranking > localTopRankings.size()) {
            return null;
        }
        return localTopRankings.get(ranking - 1);
    }

    public synchronized int getRanking(UUID uniqueId) {
        return localRankingCache.getOrDefault(uniqueId, 0);
    }

    public int getElo(UUID uniqueId) {
        try {
            Double score = rankingSet.getScore(uniqueId.toString());
            return score != null ? score.intValue() : 0;
        } catch (Exception e) {
            API.getLogger().log(Level.SEVERE, e, () -> "Error getting ELO for " + uniqueId);
            return 0;
        }
    }

    public int getLiveRanking(UUID uniqueId) {
        try {
            Integer rank = rankingSet.revRank(uniqueId.toString());
            return rank != null ? rank + 1 : 0;
        } catch (Exception e) {
            API.getLogger().log(Level.SEVERE, e, () -> "Error getting live ranking for " + uniqueId);
            return 0;
        }
    }

    public synchronized List<RankingData> getTopRankings(int count) {
        if (localTopRankings.isEmpty()) {
            return Collections.emptyList();
        }
        return Collections.unmodifiableList(
                localTopRankings.subList(0, Math.min(count, localTopRankings.size()))
        );
    }

    public synchronized List<RankingData> getTopRankings(int count, int offset) {
        if (localTopRankings.isEmpty() || offset >= localTopRankings.size()) {
            return Collections.emptyList();
        }

        return Collections.unmodifiableList(
                localTopRankings.subList(offset, Math.min(offset + count, localTopRankings.size()))
        );
    }

    public synchronized int getMinimumCachedElo() {
        if (localTopRankings.isEmpty()) {
            return 0;
        }
        return localTopRankings.getLast().getElo();
    }

    public long getTotalRankedPlayers() {
        return rankingSet.size();
    }

    @Getter
    public static class RankingData {
        private final UUID uniqueId;
        private final int elo;

        public RankingData(UUID uniqueId, int elo) {
            this.uniqueId = uniqueId;
            this.elo = elo;
        }
    }
}