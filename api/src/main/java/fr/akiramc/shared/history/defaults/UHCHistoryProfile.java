package fr.akiramc.shared.history.defaults;

import fr.akiramc.shared.history.HistoryProfile;

public interface UHCHistoryProfile extends HistoryProfile {

    int getKills();

    void setKills(int kills);

    int getDeaths();

    void setDeaths(int deaths);

    long getDeathTime();

    void setDeathTime(long deathTime);

    int getMinedDiamonds();

    void setMinedDiamonds(int minedDiamonds);

    int getMinedGold();

    void setMinedGold(int minedGold);

}
