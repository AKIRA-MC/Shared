package fr.akiramc.shared.history.profile.defaults;

import fr.akiramc.shared.history.profile.HistoryProfile;
import fr.akiramc.shared.history.profile.defaults.data.ProfileDeathData;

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

    ProfileDeathData getDeathData();
}
