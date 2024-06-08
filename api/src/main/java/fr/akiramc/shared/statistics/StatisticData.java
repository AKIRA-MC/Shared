package fr.akiramc.shared.statistics;

import java.util.Collection;

/**
 * This interface is the default statistic data that is used to store the statistics of the player.
 */
public interface StatisticData {
    /**
     * Returns the name of the player
     *
     * @return The name of the player
     */
    String getName();

    /**
     * Returns the kills of the player
     *
     * @return The kills of the player
     */
    int getKills();

    /**
     * Returns the deaths of the player
     *
     * @return The deaths of the player
     */
    int getDeaths();

    /**
     * Sets the name of the player
     *
     * @param deaths The deaths to set
     */
    void setDeaths(int deaths);

    /**
     * Returns the matches of the player
     *
     * @return The matches of the player
     */
    int getMatches();

    /**
     * Sets the matches of the player
     *
     * @param matches The matches to set
     */
    void setMatches(int matches);

    /**
     * Returns the wins of the player
     *
     * @return The wins of the player
     */
    int getWins();

    /**
     * Sets the wins of the player
     *
     * @param wins The wins to set
     */
    void setWins(int wins);

    /**
     * Returns the losses of the player
     *
     * @return The losses of the player
     */
    int getLosses();

    /**
     * Returns the current kill streak of the player
     *
     * @return The current kill streak of the player
     */
    int getKillStreak();

    /**
     * Sets the current kill streak of the player
     *
     * @param killStreak The kill streak to set
     */
    void setKillStreak(int killStreak);

    /**
     * Returns the highest kill streak of the player
     *
     * @return The highest kills of the player
     */
    int getHighestKills();

    /**
     * Sets the highest kill streak of the player
     *
     * @param highestKills The highest kills to set
     */
    void setHighestKills(int highestKills);

    /**
     * Returns the fastest match of the player
     *
     * @return The fastest match of the player
     */
    long getFastestMatch();

    /**
     * Sets the fastest match of the player
     *
     * @param fastestMatch The fastest match to set
     */
    void setFastestMatch(long fastestMatch);

    /**
     * Returns the longest match of the player
     *
     * @return The longest match of the player
     */
    long getLongestMatch();

    /**
     * Sets the longest match of the player
     *
     * @param longestMatch The longest match to set
     */
    void setLongestMatch(long longestMatch);

    /**
     * Returns the play time of the player
     *
     * @return The play time of the player
     */
    long getPlayTime();

    /**
     * Sets the play time of the player
     *
     * @param playTime The play time to set
     */
    void setPlayTime(long playTime);

    /**
     * Returns the damage dealt by the player
     *
     * @return The damage dealt by the player
     */
    float getDamageDealt();

    /**
     * Sets the damage dealt by the player
     *
     * @param damageDealt The damage dealt to set
     */
    void setDamageDealt(float damageDealt);

    /**
     * Returns the damage taken by the player
     *
     * @return The damage taken by the player
     */
    float getDamageTaken();

    /**
     * Sets the damage taken by the player
     *
     * @param damageTaken The damage taken to set
     */
    void setDamageTaken(float damageTaken);

    /**
     * This method returns an unmodifiable collection of the players that killed the player.
     * Use {@link #addPlayerDeath(String)} to add a player that killed the player.
     *
     * @return The players that killed the player
     */
    Collection<String> getPlayerDeaths();

    /**
     * Adds the player that killed the player to the death list
     *
     * @param playerDeath The player that killed the player
     */
    void addPlayerDeath(String playerDeath);

    /**
     * This method returns an unmodifiable collection of the players that the player killed.
     * Use {@link #addPlayerKill(String)} to add a player that the player killed.
     *
     * @return The players that the player killed
     */
    Collection<String> getPlayerKills();

    /**
     * Adds the player that the player killed to the kill list
     *
     * @param playerKill The player that the player killed
     */
    void addPlayerKill(String playerKill);
}
