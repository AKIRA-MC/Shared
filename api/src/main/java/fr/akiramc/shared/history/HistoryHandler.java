package fr.akiramc.shared.history;

import fr.akiramc.shared.API;
import fr.akiramc.shared.history.data.HistoryData;
import fr.akiramc.shared.history.defaults.HistoryAllStars;
import fr.akiramc.shared.history.defaults.HistoryJJK;
import fr.akiramc.shared.history.defaults.HistoryWano;

import java.util.UUID;
import java.util.function.Consumer;

/**
 * The history handler is used to load and save the history data of a player
 *
 * @see API#getHistoryHandler()
 */
public interface HistoryHandler {
    /**
     * Load the history data of a player
     * The consumer will accept the history data, if the player has no history data, the consumer will accept null
     * The method is run asynchronously and the consumer is run on the main thread
     *
     * @param id       The unique id of the player
     * @param consumer The consumer to accept the history data
     */
    void loadHistory(UUID id, Consumer<HistoryData<?>> consumer);

    /**
     * Load the history data of a player
     * The consumer will accept the history data, if the player has no history data, the consumer will accept null
     * The method is run asynchronously and the consumer is run on the main thread
     *
     * @param player   The unique id of the player
     * @param consumer The consumer to accept the history data
     */
    void loadHistoryFromPlayer(UUID player, Consumer<HistoryData<?>> consumer);

    /**
     * Save the history data of a player asynchronously
     *
     * @param historyData The history data to save
     */
    void saveHistory(HistoryData<?> historyData);

    /**
     * Create the history data of the JJK game
     *
     * @return The history data of the JJK game
     */
    HistoryData<HistoryJJK> createJJKHistory();

    /**
     * Create the history data of the Wano game
     *
     * @return The history data of the Wano game
     */
    HistoryData<HistoryWano> createWanoHistory();

    /**
     * Create the history data of the AllStars game
     *
     * @return The history data of the AllStars game
     */
    HistoryData<HistoryAllStars> createAllStarsHistory();
}
