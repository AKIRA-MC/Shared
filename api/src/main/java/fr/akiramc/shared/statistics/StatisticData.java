package fr.akiramc.shared.statistics;

import java.util.Collection;

public interface StatisticData {
    /**
     * @return The name of the player
     */
    String getName();

    /**
     * @return The kills of the player
     */
    int getKills();

    /**
     * @return The deaths of the player
     */
    int getDeaths();

    /**
     * @param deaths The deaths to set
     */
    void setDeaths(int deaths);

    /**
     * @return The matches of the player
     */
    int getMatches();

    /**
     * @param matches The matches to set
     */
    void setMatches(int matches);

    /**
     * @return The wins of the player
     */
    int getWins();

    /**
     * @param wins The wins to set
     */
    void setWins(int wins);

    /**
     * @return The losses of the player
     */
    int getLosses();

    /**
     * @return The current kill streak of the player
     */
    int getKillStreak();

    /**
     * @param killStreak The kill streak to set
     */
    void setKillStreak(int killStreak);

    /**
     * @return The highest kills of the player
     */
    int getHighestKills();

    /**
     * @param highestKills The highest kills to set
     */
    void setHighestKills(int highestKills);

    /**
     * @return The fastest match of the player
     */
    long getFastestMatch();

    /**
     * @param fastestMatch The fastest match to set
     */
    void setFastestMatch(long fastestMatch);

    /**
     * @return The longest match of the player
     */
    long getLongestMatch();

    /**
     * @param longestMatch The longest match to set
     */
    void setLongestMatch(long longestMatch);

    /**
     * @return The play time of the player
     */
    long getPlayTime();

    /**
     * @param playTime The play time to set
     */
    void setPlayTime(long playTime);

    /**
     * @return The damage dealt by the player
     */
    float getDamageDealt();

    /**
     * @param damageDealt The damage dealt to set
     */
    void setDamageDealt(float damageDealt);

    /**
     * @return The damage taken by the player
     */
    float getDamageTaken();

    /**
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
