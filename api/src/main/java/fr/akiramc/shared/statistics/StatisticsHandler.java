package fr.akiramc.shared.statistics;

import fr.akiramc.shared.API;
import fr.akiramc.shared.statistics.model.StatisticModel;

import java.util.UUID;
import java.util.function.Consumer;

/**
 * This interface is used to handle the statistics of the server.
 *
 * @see API#getStatisticsHandler()
 */
public interface StatisticsHandler {
    /**
     * This method loads asynchronously the model of the player from the database.
     * The consumer will be called when the model is loaded.
     * The model should not be null, although it is preferable to check it.
     *
     * @param playerId The player id to load the model from
     * @param consumer The consumer to accept the model
     */
    void loadModel(UUID playerId, Consumer<StatisticModel> consumer);

    /**
     * This method saves the model of the player to the database.
     *
     * @param playerId The player id to save the model to
     * @param model    The model to save
     */
    void updateModel(UUID playerId, StatisticModel model);

    StatisticModel loadModelSync(UUID playerId);
}
