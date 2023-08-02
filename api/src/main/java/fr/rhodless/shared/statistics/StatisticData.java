package fr.rhodless.shared.statistics;

import java.util.Collection;
import java.util.UUID;

public interface StatisticData {
    int getKills();

    void setKills(int kills);

    int getDeaths();

    void setDeaths(int deaths);

    int getMatches();

    void setMatches(int matches);

    int getWins();

    void setWins(int wins);

    int getLosses();

    void setLosses(int losses);

    int getKillStreak();

    void setKillStreak(int killStreak);

    int getHighestKills();

    void setHighestKills(int highestKills);

    int getFastestMatch();

    void setFastestMatch(int fastestMatch);

    int getLongestMatch();

    void setLongestMatch(int longestMatch);

    long getPlayTime();

    void setPlayTime(long playTime);

    Collection<String> getPlayerDeaths();

    void addPlayerDeath(String playerDeath);

    Collection<String> getPlayerKills();

    void addPlayerKill(String playerKill);
}
