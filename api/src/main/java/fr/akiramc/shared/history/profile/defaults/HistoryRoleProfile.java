package fr.akiramc.shared.history.profile.defaults;

public interface HistoryRoleProfile {
    /**
     * @return The role name of the player
     */
    String getRoleName();

    /**
     * @param roleName The role name of the player
     */
    void setRoleName(String roleName);

    /**
     * @return The camp name of the player
     */
    String getCampName();

    /**
     * @param campName The camp name of the player
     */
    void setCampName(String campName);
}
