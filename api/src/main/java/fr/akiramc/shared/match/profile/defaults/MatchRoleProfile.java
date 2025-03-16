package fr.akiramc.shared.match.profile.defaults;

/**
 * This interface is used to represent the profile of a player in the Role match system.
 */
public interface MatchRoleProfile extends MatchUHCProfile {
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

    boolean hasRole();
}
