package fr.akiramc.shared.match.data;

import fr.akiramc.shared.match.Match;

import java.util.UUID;

/**
 * This interface is used to represent the data of a match.
 *
 * @param <T> The match type
 */
public interface MatchData<T extends Match> {
    /**
     * Returns the unique id of the match data
     *
     * @return The unique id of the match data
     */
    UUID getId();

    /**
     * Returns the time of the match data
     *
     * @return The time of the match data
     */
    long getTime();

    /**
     * Returns the match data (always extends Match)
     *
     * @return The match data (always extends Match)
     */
    T getMatch();

    String getModeId();
}
