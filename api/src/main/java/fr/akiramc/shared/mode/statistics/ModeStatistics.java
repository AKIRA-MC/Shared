package fr.akiramc.shared.mode.statistics;

import fr.akiramc.shared.match.Match;
import fr.akiramc.shared.statistics.StatisticData;
import fr.akiramc.shared.statistics.model.StatisticModel;
import org.jetbrains.annotations.Nullable;

public interface ModeStatistics {
    boolean isEnable();

    void setEnable(boolean enable);

    StatisticsType getStatistic();

    void setStatistic(String statistic);

    @Nullable
    StatisticData getStatistic(StatisticModel statisticModel, int season);

    @Nullable
    StatisticData getStatistic(StatisticModel statisticModel);

    @Nullable
    Class<? extends Match> getMatchClass();
}
