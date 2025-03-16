package fr.akiramc.shared.mode.statistics;

import fr.akiramc.shared.match.ClientMatch;
import fr.akiramc.shared.match.Match;
import fr.akiramc.shared.match.defaults.*;
import fr.akiramc.shared.match.impl.ClientMatchClassic;
import fr.akiramc.shared.match.impl.ClientMatchRole;
import fr.akiramc.shared.statistics.StatisticData;
import fr.akiramc.shared.statistics.model.StatisticModel;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.function.BiFunction;

@Getter
@RequiredArgsConstructor
public enum ClientStatisticsType implements StatisticsType {
    NONE("Aucun", null, null),
    ALL_STARS("AllStars", StatisticModel::getRoleAllStarsData, ClientMatchRole.class),
    JJK("JJK", StatisticModel::getRoleJJKData, ClientMatchRole.class),
    UHC("Classic", StatisticModel::getClassicData, ClientMatchClassic.class),
    TAUPE_GUN("TaupeGun", StatisticModel::getTaupeGunData, ClientMatchClassic.class),
    SWITCH("Switch", StatisticModel::getSwitchData, ClientMatchClassic.class);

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
