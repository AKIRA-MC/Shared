package fr.akiramc.shared.statistics.model;

import fr.akiramc.shared.statistics.defaults.list.JJKStatisticData;

import java.util.UUID;

public interface StatisticModel {
    int SEASON_CURRENT = 1;

    UUID getPlayerId();

    JJKStatisticData getRoleJJKData(int season);
}
