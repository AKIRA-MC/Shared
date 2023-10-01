package fr.akiramc.shared.history.profile.defaults;

import fr.akiramc.shared.history.profile.HistoryProfile;

public interface RoleHistoryProfile extends HistoryProfile {

    String getRoleName();

    void setRoleName(String role);

    String getCamp();

    void setCamp(String camp);

}
