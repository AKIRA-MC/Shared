package fr.akiramc.shared.match;

import fr.akiramc.shared.API;
import fr.akiramc.shared.match.data.MatchData;
import fr.akiramc.shared.match.defaults.MatchAS;
import fr.akiramc.shared.match.defaults.MatchJJK;
import fr.akiramc.shared.match.defaults.MatchUHC;
import fr.akiramc.shared.match.profile.defaults.MatchUHCProfile;
import fr.akiramc.shared.match.win.MatchWinData;

import java.util.Collection;
import java.util.UUID;
import java.util.function.Consumer;

/**
 * The match handler is used to load and save the match data of a player
 *
 * @see API#getMatchHandler()
 */
public interface MatchHandler {

    /**
     * Get the match data of a player
     *
     * @param ids The unique ids of the players
     * @return The match data of the players
     */
    Collection<MatchData<?>> getMatches(Collection<UUID> ids);

    /**
     * Get the match data of a player
     *
     * @param id The unique id of the player
     * @return The match data of the player
     */
    MatchData<?> getMatch(UUID id);

    /**
     * Get the match data of a player
     *
     * @param id   The unique id of the player
     * @param type The type of the match data
     * @param <T>  The type of the match data
     * @return The match data of the player
     */
    <T extends Match> MatchData<T> getMatch(UUID id, Class<T> type);

    /**
     * Load the match data of a player
     * The consumer will accept the match data, if the player has no match data, the consumer will accept null
     * The method is run asynchronously and the consumer is run on the main thread
     *
     * @param id       The unique id of the player
     * @param consumer The consumer to accept the match data
     */
    void loadMatch(UUID id, Consumer<MatchData<?>> consumer);

    /**
     * Load the match data of a player
     * The consumer will accept the match data, if the player has no match data, the consumer will accept null
     * The method is run asynchronously and the consumer is run on the main thread
     *
     * @param player   The unique id of the player
     * @param consumer The consumer to accept the match data
     */
    void loadMatchFromPlayer(UUID player, Consumer<MatchData<?>> consumer);

    /**
     * Save the match data of a player asynchronously
     *
     * @param matchData The match data to save
     */
    void saveMatch(MatchData<?> matchData);

    void deleteMatch(UUID id);

    /**
     * Create the match data of the JJK game
     *
     * @return The match data of the JJK game
     */
    MatchData<MatchJJK> createJJKMatch();

    /**
     * Create the match data of the AllStars game
     *
     * @return The match data of the AllStars game
     */
    MatchData<MatchAS> createASMatch();

    MatchData<MatchUHC> createClassicMatch();

    MatchData<MatchUHC> createTaupeGunMatch();

    MatchData<MatchUHC> createSwitchMatch();

    <T extends Match> MatchData<T> createMatch(Class<T> type);
}
