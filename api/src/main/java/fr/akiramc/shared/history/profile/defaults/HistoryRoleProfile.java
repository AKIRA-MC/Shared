package fr.akiramc.shared.history.profile.defaults;

/**
 * This interface is used to represent the profile of a player in the Role history system.
 */
public interface HistoryRoleProfile {
    /**
     * Returns the role name of the player
     *
     * @return The role name of the player
     */
    String getRoleName();

    /**
     * Sets the role name of the player
     *
     * @param roleName The role name of the player
     */
    void setRoleName(String roleName);

    /**
     * Returns the camp name of the player
     *
     * @return The camp name of the player
     */
    String getCampName();

    /**
     * Sets the camp name of the player
     *
     * @param campName The camp name of the player
     */
    void setCampName(String campName);
}
