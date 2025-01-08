package fr.akiramc.shared.mode.statistics;

import fr.akiramc.shared.match.Match;
import fr.akiramc.shared.match.defaults.*;
import fr.akiramc.shared.statistics.StatisticData;
import fr.akiramc.shared.statistics.model.StatisticModel;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.function.Function;

@Getter
@RequiredArgsConstructor
public enum ClientStatisticsType implements StatisticsType {
    NONE("Aucun", null, null),
    ALL_STARS("AllStars", statisticModel -> statisticModel.getRoleAllStarsData(StatisticModel.SEASON_CURRENT), MatchAS.class),
    JJK("JJK", statisticModel -> statisticModel.getRoleJJKData(StatisticModel.SEASON_CURRENT), MatchJJK.class),
    UHC("Classic", statisticModel -> statisticModel.getClassicData(StatisticModel.SEASON_CURRENT), MatchClassic.class),
    TAUPE_GUN("TaupeGun", statisticModel -> statisticModel.getTaupeGunData(StatisticModel.SEASON_CURRENT), MatchTaupeGun.class),
    SWITCH("Switch", statisticModel -> statisticModel.getSwitchData(StatisticModel.SEASON_CURRENT), MatchSwitch.class);

    private final String name;
    private final Function<StatisticModel, StatisticData> function;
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
        return function.apply(statisticModel);
    }
}
