package fr.akiramc.shared.statistics.model;

import fr.akiramc.shared.statistics.defaults.list.JJKStatisticData;

import java.util.UUID;

public interface StatisticModel {
    UUID getPlayerId();

    JJKStatisticData getRoleJJKData();
}
