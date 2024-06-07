package fr.akiramc.shared.statistics.model;

import fr.akiramc.shared.statistics.defaults.list.AllStarsStatisticData;
import fr.akiramc.shared.statistics.defaults.list.JJKStatisticData;
import fr.akiramc.shared.statistics.defaults.list.WanoStatisticData;

import java.util.UUID;

public interface StatisticModel {
    int SEASON_CURRENT = 1;

    /**
     * @return The player id of the statistic model
     */
    UUID getPlayerId();

    /**
     * @param season The season to get the data from
     * @return The JJK data of the player
     */
    JJKStatisticData getRoleJJKData(int season);

    /**
     * @param season The season to get the data from
     * @return The Wano data of the player
     */
    WanoStatisticData getRoleWanoData(int season);

    /**
     * @param season The season to get the data from
     * @return The All Stars data of the player
     */
    AllStarsStatisticData getRoleAllStarsData(int season);
}
