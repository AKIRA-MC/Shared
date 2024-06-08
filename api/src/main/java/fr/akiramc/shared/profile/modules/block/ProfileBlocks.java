package fr.akiramc.shared.profile.modules.block;

import java.util.Collection;

/**
 * Represents the block list of a profile
 */
public interface ProfileBlocks {
    /**
     * Returns the names of the blocked profiles, the collection is unmodifiable and should be modified using the
     * {@link #addIgnored(String)} and {@link #removeIgnored(String)} methods
     * <p>
     * Since the method returns a list of names, the names are not guaranteed to be valid
     *
     * @return The names of the blocked profiles
     */
    Collection<String> getIgnoredPlayers();

    /**
     * Checks if a player is ignored
     *
     * @param ignoredPlayer The name of the player to check
     * @return If the player is ignored
     */
    boolean isIgnored(String ignoredPlayer);

    /**
     * Adds a player to the ignored list
     *
     * @param ignoredPlayer The name of the player to add to the ignored list
     */
    void addIgnored(String ignoredPlayer);

    /**
     * Removes a player from the ignored list
     *
     * @param ignoredPlayer The name of the player to remove from the ignored list
     */
    void removeIgnored(String ignoredPlayer);
}
