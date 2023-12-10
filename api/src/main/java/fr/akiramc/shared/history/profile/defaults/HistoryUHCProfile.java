package fr.akiramc.shared.history.profile.defaults;

import fr.akiramc.shared.history.profile.HistoryProfile;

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
}
