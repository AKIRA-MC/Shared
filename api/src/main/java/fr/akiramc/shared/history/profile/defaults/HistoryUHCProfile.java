package fr.akiramc.shared.history.profile.defaults;

import fr.akiramc.shared.history.data.HistoryDeathData;
import fr.akiramc.shared.history.data.HistoryKillData;
import fr.akiramc.shared.history.profile.HistoryProfile;

import java.util.Collection;
import java.util.UUID;

public interface HistoryUHCProfile extends HistoryProfile {
    /**
     * @return The number of the golden apple eaten
     */
    int getGoldenAppleEaten();

    /**
     * @param goldenAppleEaten The number of the golden apple eaten
     */
    void setGoldenAppleEaten(int goldenAppleEaten);

    /**
     * @return The number of arrow shot
     */
    int getArrowShot();

    /**
     * @param arrowShot The number of the arrow shot
     */
    void setArrowShot(int arrowShot);

    /**
     * @return The number of the arrow hit
     */
    int getArrowHit();

    /**
     * @param arrowHit The number of the arrow hit
     */
    void setArrowHit(int arrowHit);

    /**
     * @return The number of damage taken
     */
    double getDamageTaken();

    /**
     * @param damageTaken The number of damage taken
     */
    void setDamageTaken(double damageTaken);

    /**
     * @return The number of damage dealt
     */
    double getDamageDealt();

    /**
     * @param damageDealt The number of damage dealt
     */
    void setDamageDealt(double damageDealt);

    /**
     * @return The number of the player's kills
     */
    int getKills();

    /**
     * @param kills The number of the player's kills
     */
    void setKills(int kills);

    /**
     * @return The number of the player's assists
     */
    int getAssists();

    /**
     * @param assists The number of the player's assists
     */
    void setAssists(int assists);

    /**
     * @return The number of diamonds mined
     */
    int getMinedDiamonds();

    /**
     * @param minedDiamonds The number of diamonds mined
     */
    void setMinedDiamonds(int minedDiamonds);

    /**
     * @return The number of gold mined
     */
    int getMinedGold();

    /**
     * @param minedGold The number of gold mined
     */
    void setMinedGold(int minedGold);

    /**
     * @return The number of iron mined
     */
    Collection<HistoryKillData> getKillData();

    /**
     * @param uniqueId The unique id of the player
     * @param time     The time of the kill
     */
    void addKillData(UUID uniqueId, long time);

    /**
     * @return The number of the player's deaths
     */
    HistoryDeathData getDeathData();

    /**
     * @param uniqueId The unique id of the player
     * @param time     The time of the death
     */
    void setDeathData(UUID uniqueId, long time);

    /**
     * @return If the player is dead
     */
    boolean isDead();
}
