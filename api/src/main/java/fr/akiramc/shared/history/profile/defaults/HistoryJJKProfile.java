package fr.akiramc.shared.history.profile.defaults;

public interface HistoryJJKProfile extends HistoryUHCProfile, HistoryRoleProfile {
    int getCursedSpiritsKills();

    void setCursedSpiritsKills(int cursedSpiritsKills);

    int getExtensionsReceived();

    void setExtensionsReceived(int extensionsReceived);

    int getExtensionsGiven();

    void setExtensionsGiven(int extensionsGiven);

    int getCorpsesReported();

    void setCorpsesReported(int corpsesReported);
}
