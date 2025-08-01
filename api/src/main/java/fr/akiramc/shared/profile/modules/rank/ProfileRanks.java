package fr.akiramc.shared.profile.modules.rank;

import java.util.Collection;

public interface ProfileRanks {
    /**
     * Returns the rank of the player, the collection is unmodifiable
     * Use {@link #addGrant(ProfileGrant)} and {@link #deleteGrant(ProfileGrant)} to modify the grants
     *
     * @return The list of all grants of the player
     */
    Collection<ProfileGrant> getAllGrants();

    boolean isValidOnCurrentServer(ProfileGrant grant);

    /**
     * Returns the active grant of the player
     *
     * @return The active grant of the player
     */
    ProfileGrant getActiveGrant();

    /**
     * Returns the active grants of the player
     *
     * @return The active grants of the player
     */
    Collection<ProfileGrant> getActiveGrants();

    /**
     * Deletes a grant
     *
     * @param grant The grant to delete
     */
    void deleteGrant(ProfileGrant grant);

    /**
     * Adds a grant
     *
     * @param grant The grant to add
     */
    void addGrant(ProfileGrant grant);

    /**
     * Returns a grant by its id
     *
     * @param id The id of the grant
     * @return The grant
     */
    ProfileGrant getGrant(String id);

    /**
     * This method looks through all the grants and returns the highest weight
     * to determine if the player has the permission
     *
     * @param weight The weight to check
     * @return If the player has the permission
     */
    boolean hasPermission(int weight);

    /**
     * This method looks through all the grants and returns if any ranks
     * has the moderator permission
     *
     * @return If the player is a moderator
     */
    boolean isModerator();

    /**
     * This method looks through all the grants and returns if any ranks
     * has the unlimited hosts permission
     *
     * @return If the player has unlimited hosts
     */
    boolean hasUnlimitedHosts();

    /**
     * This method looks through all the grants and returns the color
     * of the highest rank
     *
     * @return The color of the highest rank
     */
    String getColor();
}
