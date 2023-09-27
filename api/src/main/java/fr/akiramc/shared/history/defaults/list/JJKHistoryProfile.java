package fr.akiramc.shared.history.defaults.list;

import fr.akiramc.shared.history.defaults.RoleHistoryProfile;
import fr.akiramc.shared.history.defaults.UHCHistoryProfile;

public interface JJKHistoryProfile extends UHCHistoryProfile, RoleHistoryProfile {

    int getCorpsesReported();

    void setCorpsesReported(int corpsesReported);

    int getCursedSpiritsKilled();

    void setCursedSpiritsKilled(int cursedSpiritsKilled);

    int getExtensionsReceived();

    void setExtensionsReceived(int extensionsReceived);

    int getExtensionsGiven();

    void setExtensionsGiven(int extensionsGiven);

}
