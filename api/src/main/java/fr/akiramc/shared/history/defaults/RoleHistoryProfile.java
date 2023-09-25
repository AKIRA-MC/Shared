package fr.akiramc.shared.history.defaults;

import fr.akiramc.shared.history.HistoryProfile;

public interface RoleHistoryProfile extends HistoryProfile {

    String getRole();

    void setRole(String role);

    String getCamp();

    void setCamp(String camp);

}
