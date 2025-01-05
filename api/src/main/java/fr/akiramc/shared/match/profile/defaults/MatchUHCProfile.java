package fr.akiramc.shared.match.profile.defaults;

import fr.akiramc.shared.match.data.MatchDeathData;
import fr.akiramc.shared.match.data.MatchKillData;
import fr.akiramc.shared.match.profile.MatchProfile;

import java.util.Collection;
import java.util.UUID;

/**
 * This interface is used to represent the profile of a player in the UHC match system.
 */
public interface MatchUHCProfile extends MatchProfile {
    String getTeamName();

    void setTeamName(String teamName);

    boolean hasTeam();

    /**
     * Returns the number of the golden apple eaten
     *
     * @return The number of the golden apple eaten
     */
    int getGoldenAppleEaten();

    /**
     * Set the number of the golden apple eaten
     *
     * @param goldenAppleEaten The number of the golden apple eaten
     */
    void setGoldenAppleEaten(int goldenAppleEaten);

    /**
     * Set the number of arrows shot
     *
     * @return The number of arrow shot
     */
    int getArrowShot();

    /**
     * Set the number of arrows shot
     *
     * @param arrowShot The number of the arrow shot
     */
    void setArrowShot(int arrowShot);

    /**
     * Returns the number of arrows hit
     *
     * @return The number of the arrow hit
     */
    int getArrowHit();

    /**
     * Set the number of the arrow hit
     *
     * @param arrowHit The number of the arrow hit
     */
    void setArrowHit(int arrowHit);

    /**
     * Returns the number of damage taken
     *
     * @return The number of damage taken
     */
    double getDamageTaken();

    /**
     * Set the number of damage taken
     *
     * @param damageTaken The number of damage taken
     */
    void setDamageTaken(double damageTaken);

    /**
     * Returns the number of damage dealt
     *
     * @return The number of damage dealt
     */
    double getDamageDealt();

    /**
     * Set the number of damage dealt
     *
     * @param damageDealt The number of damage dealt
     */
    void setDamageDealt(double damageDealt);

    /**
     * Returns the number of the player's kills
     *
     * @return The number of the player's kills
     */
    int getKills();

    /**
     * Set the number of the player's kills
     *
     * @param kills The number of the player's kills
     */
    void setKills(int kills);

    /**
     * Set the number of the player's assists
     *
     * @return The number of the player's assists
     */
    int getAssists();

    /**
     * Set the number of the player's assists
     *
     * @param assists The number of the player's assists
     */
    void setAssists(int assists);

    /**
     * Returns the number of diamonds mined
     *
     * @return The number of diamonds mined
     */
    int getMinedDiamonds();

    /**
     * Set the number of diamonds mined
     *
     * @param minedDiamonds The number of diamonds mined
     */
    void setMinedDiamonds(int minedDiamonds);

    /**
     * Returns the number of gold mined
     *
     * @return The number of gold mined
     */
    int getMinedGold();

    /**
     * Set the number of gold mined
     *
     * @param minedGold The number of gold mined
     */
    void setMinedGold(int minedGold);

    /**
     * Returns the number of iron mined
     *
     * @return The number of iron mined
     */
    Collection<MatchKillData> getKillData();

    /**
     * Adds a kill data to the player
     *
     * @param uniqueId The unique id of the player
     * @param time     The time of the kill
     */
    void addKillData(UUID uniqueId, long time);

    /**
     * Returns the number of the player's deaths
     *
     * @return The number of the player's deaths
     */
    MatchDeathData getDeathData();

    /**
     * Set the death data of the player
     *
     * @param uniqueId The unique id of the player
     * @param time     The time of the death
     */
    void setDeathData(UUID uniqueId, long time);

    /**
     * Returns if the player is dead
     *
     * @return If the player is dead
     */
    boolean isDead();
}
