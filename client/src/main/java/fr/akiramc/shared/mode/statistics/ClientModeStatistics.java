package fr.akiramc.shared.mode.statistics;

import fr.akiramc.shared.match.Match;
import fr.akiramc.shared.statistics.StatisticData;
import fr.akiramc.shared.statistics.model.StatisticModel;
import lombok.*;
import org.jetbrains.annotations.Nullable;


public class ClientModeStatistics implements ModeStatistics {
    @Getter
    @Setter
    private boolean enable = false;
    private String statistic = ClientStatisticsType.NONE.getName();

    @Override
    public StatisticsType getStatistic() {
        StatisticsType type = ClientStatisticsType.fromName(statistic);
        if (type == null) {
            return ClientStatisticsType.NONE;
        }
        return type;
    }

    @Override
    public void setStatistic(String statistic) {
        this.statistic = statistic;
    }

    @Nullable
    @Override
    public StatisticData getStatistic(StatisticModel statisticModel, int season) {
        return getStatistic().getStatistic(statisticModel, season);
    }

    @Nullable
    @Override
    public StatisticData getStatistic(StatisticModel statisticModel) {
        return getStatistic().getStatistic(statisticModel);
    }

    @Nullable
    @Override
    public Class<? extends Match> getMatchClass() {
        return getStatistic().getMatchClass();
    }
}
