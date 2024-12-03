package fr.akiramc.shared.mode.statistics;

import fr.akiramc.shared.match.Match;
import fr.akiramc.shared.statistics.StatisticData;
import fr.akiramc.shared.statistics.model.StatisticModel;
import org.jetbrains.annotations.Nullable;

public interface StatisticsType {
    String getName();

    @Nullable
    StatisticData getStatistic(StatisticModel statisticModel);

    Class<? extends Match> getMatchClass();
}
