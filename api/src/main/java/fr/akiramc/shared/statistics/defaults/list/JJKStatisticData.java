package fr.akiramc.shared.statistics.defaults.list;

import fr.akiramc.shared.statistics.defaults.RoleStatisticData;

public interface JJKStatisticData extends RoleStatisticData {
    int getCursedSpiritsKills();

    void setCursedSpiritsKills(int cursedSpiritsKills);

    int getExtensionsReceived();

    void setExtensionsReceived(int extensionsReceived);

    int getExtensionsGiven();

    void setExtensionsGiven(int extensionsGiven);

    int getCorpsesReported();

    void setCorpsesReported(int corpsesReported);
}
