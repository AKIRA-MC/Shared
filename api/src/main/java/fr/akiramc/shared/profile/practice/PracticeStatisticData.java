package fr.akiramc.shared.profile.practice;

public interface PracticeStatisticData {
    int getElo();

    void setElo(int elo);

    int getHighestElo();

    void setHighestElo(int highestElo);

    int getWins();

    void setWins(int wins);

    int getMatches();

    void setMatches(int matches);

    int getWinStreak();

    void setWinStreak(int winStreak);

    int getHighestWinStreak();

    void setHighestWinStreak(int highestWinStreak);

    int getUpRankElo();

    void setUpRankElo(int upRankElo);

    int getDownRankElo();

    void setDownRankElo(int downRankElo);

    boolean isUpRankMatch();

    void setUpRankMatch(boolean upRankMatch);

    boolean isDownRankMatch();

    void setDownRankMatch(boolean downRankMatch);
}
