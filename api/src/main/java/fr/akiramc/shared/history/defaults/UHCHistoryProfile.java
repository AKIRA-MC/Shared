package fr.akiramc.shared.history.defaults;

import fr.akiramc.shared.history.HistoryProfile;

public interface UHCHistoryProfile extends HistoryProfile {
    int getKills();

    void setKills(int kills);

    int getAssists();

    void setAssists(int assists);

    long getDeathTime();

    void setDeathTime(long deathTime);

    int getMinedDiamonds();

    void setMinedDiamonds(int minedDiamonds);

    int getMinedGold();

    void setMinedGold(int minedGold);

}
