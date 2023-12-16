package fr.akiramc.shared.history.profile.defaults;

import fr.akiramc.shared.history.data.HistoryDeathData;
import fr.akiramc.shared.history.data.HistoryKillData;
import fr.akiramc.shared.history.profile.HistoryProfile;

import java.util.Collection;
import java.util.UUID;

public interface HistoryUHCProfile extends HistoryProfile {
    int getGoldenAppleEaten();

    void setGoldenAppleEaten(int goldenAppleEaten);

    int getArrowShot();

    void setArrowShot(int arrowShot);

    int getArrowHit();

    void setArrowHit(int arrowHit);

    double getDamageTaken();

    void setDamageTaken(double damageTaken);

    double getDamageDealt();

    void setDamageDealt(double damageDealt);

    int getKills();

    void setKills(int kills);

    int getAssists();

    void setAssists(int assists);

    int getMinedDiamonds();

    void setMinedDiamonds(int minedDiamonds);

    int getMinedGold();

    void setMinedGold(int minedGold);

    Collection<HistoryKillData> getKillData();

    void addKillData(UUID uniqueId, long time);

    HistoryDeathData getDeathData();

    void setDeathData(UUID uniqueId, long time);

    boolean isDead();
}
