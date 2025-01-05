package fr.akiramc.shared.match.win;

import java.util.Collection;
import java.util.Set;
import java.util.UUID;

/**
 * This interface is used to represent the winners of a game in the match system.
 */
public interface MatchWinData {
    /**
     * Returns the winners of the game
     *
     * @return The winners of the game
     */
    Collection<UUID> getWinners();

    /**
     * Add a winner to the game
     *
     * @param winner The winner of the game to add
     */
    void addWinner(UUID winner);

    /**
     * @param winner The winner of the game to remove
     */
    void removeWinner(UUID winner);

    /**
     * @param winners The winners of the game to add
     */
    void addAllWinners(Set<UUID> winners);

    String getTeamName();

    void setTeamName(String teamName);

    boolean hasTeam();
}
