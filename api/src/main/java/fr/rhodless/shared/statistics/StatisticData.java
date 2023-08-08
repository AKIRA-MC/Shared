package fr.rhodless.shared.statistics;

import java.util.Collection;
import java.util.UUID;

public interface StatisticData {
    String getName();

    int getKills();

    int getDeaths();

    void setDeaths(int deaths);

    int getMatches();

    void setMatches(int matches);

    int getWins();

    void setWins(int wins);

    int getLosses();

    int getKillStreak();

    void setKillStreak(int killStreak);

    int getHighestKills();

    void setHighestKills(int highestKills);

    long getFastestMatch();

    void setFastestMatch(long fastestMatch);

    long getLongestMatch();

    void setLongestMatch(long longestMatch);

    long getPlayTime();

    void setPlayTime(long playTime);

    Collection<String> getPlayerDeaths();

    void addPlayerDeath(String playerDeath);

    Collection<String> getPlayerKills();

    void addPlayerKill(String playerKill);
}
