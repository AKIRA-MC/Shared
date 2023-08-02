package fr.rhodless.shared.statistics.model;

import fr.rhodless.shared.statistics.defaults.list.JJKStatisticData;

import java.util.UUID;

public interface StatisticModel {
    UUID getPlayerId();

    JJKStatisticData getRoleJJKData();
}
