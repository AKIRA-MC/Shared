package fr.akiramc.shared.statistics.model;

import fr.akiramc.shared.statistics.StatisticData;
import fr.akiramc.shared.statistics.defaults.list.AllStarsStatisticData;
import fr.akiramc.shared.statistics.defaults.list.JJKStatisticData;
import fr.akiramc.shared.statistics.defaults.list.UHCStatisticData;
import fr.akiramc.shared.statistics.defaults.list.WanoStatisticData;

import java.util.UUID;

/**
 * Represents the statistic model of a player.
 */
public interface StatisticModel {
    int SEASON_CURRENT = 1;

    /**
     * Returns the player id of the statistic model
     *
     * @return The player id of the statistic model
     */
    UUID getPlayerId();

    /**
     * Returns the statistic data for the JJK game
     *
     * @param season The season to get the data from
     * @return The JJK data of the player
     */
    JJKStatisticData getRoleJJKData(int season);

    /**
     * Returns the statistic data for the Wano game
     *
     * @param season The season to get the data from
     * @return The Wano data of the player
     */
    UHCStatisticData getClassicData(int season);

    UHCStatisticData getSwitchData(int season);

    /**
     * Returns the statistic data for the All Stars game
     *
     * @param season The season to get the data from
     * @return The All Stars data of the player
     */
    AllStarsStatisticData getRoleAllStarsData(int season);
}
