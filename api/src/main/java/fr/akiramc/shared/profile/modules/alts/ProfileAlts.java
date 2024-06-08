package fr.akiramc.shared.profile.modules.alts;

import java.util.Collection;
import java.util.UUID;

/**
 * Represents the alts of a profile.
 */
public interface ProfileAlts {
    /**
     * Returns the alts of the profile.
     *
     * @return The alts of the profile
     */
    Collection<Alt> getAlts();

    /**
     * Returns if the alt is an alt of the profile.
     *
     * @param alt The alt to check
     * @return If the alt is an alt of the profile
     */
    boolean isAlt(UUID alt);

    /**
     * Returns if the ip is an alt of the profile.
     *
     * @param alt The alt to add
     */
    void addAlt(Alt alt);

    /**
     * Removes the alt from the profile.
     *
     * @param alt The alt to remove
     */
    void removeAlt(UUID alt);

    /**
     * Returns the alts matching the ip.
     *
     * @param ip The ip to check
     * @return The alts matching the ip
     */
    Collection<Alt> getMatchingAlts(String ip);

    /**
     * Refreshes the alts of the profile
     */
    void refresh();
}
