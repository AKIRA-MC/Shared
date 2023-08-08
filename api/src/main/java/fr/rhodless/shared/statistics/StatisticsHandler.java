package fr.rhodless.shared.statistics;

import fr.rhodless.shared.statistics.model.StatisticModel;

import java.util.UUID;
import java.util.function.Consumer;

public interface StatisticsHandler {
    void loadModel(UUID playerId, Consumer<StatisticModel> consumer);

    void updateModel(UUID playerId, StatisticModel model);
}
