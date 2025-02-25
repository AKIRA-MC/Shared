package fr.akiramc.shared.mode.statistics;

import fr.akiramc.shared.match.Match;
import fr.akiramc.shared.match.defaults.*;
import fr.akiramc.shared.statistics.StatisticData;
import fr.akiramc.shared.statistics.model.StatisticModel;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.function.TriFunction;

import java.util.function.BiFunction;
import java.util.function.Function;

@Getter
@RequiredArgsConstructor
public enum ClientStatisticsType implements StatisticsType {
    NONE("Aucun", null, null),
    ALL_STARS("AllStars", StatisticModel::getRoleAllStarsData, MatchAS.class),
    JJK("JJK", StatisticModel::getRoleJJKData, MatchJJK.class),
    UHC("Classic", StatisticModel::getClassicData, MatchClassic.class),
    TAUPE_GUN("TaupeGun", StatisticModel::getTaupeGunData, MatchTaupeGun.class),
    SWITCH("Switch", StatisticModel::getSwitchData, MatchSwitch.class);

    private final String name;
    private final BiFunction<StatisticModel, Integer, StatisticData> function;
    private final Class<? extends Match> matchClass;

    public static ClientStatisticsType fromName(String name) {
        ClientStatisticsType statistic = null;
        for (ClientStatisticsType statistics : values()) {
            if (statistics.getName().equalsIgnoreCase(name)) {
                statistic = statistics;
                break;
            }
        }
        return statistic;
    }

    @Override
    public StatisticData getStatistic(StatisticModel statisticModel) {
        if (function == null) {
            return null;
        }
        return function.apply(statisticModel, StatisticModel.SEASON_CURRENT);
    }

    @Override
    public StatisticData getStatistic(StatisticModel statisticModel, int season) {
        if (function == null) {
            return null;
        }
        return function.apply(statisticModel, season);
    }
}
