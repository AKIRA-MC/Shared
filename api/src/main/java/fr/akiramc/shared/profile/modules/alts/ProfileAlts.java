package fr.akiramc.shared.profile.modules.alts;

import java.util.Collection;
import java.util.UUID;

public interface ProfileAlts {
    /**
     * @return The alts of the profile
     */
    Collection<Alt> getAlts();

    /**
     * @param alt The alt to check
     * @return If the alt is an alt of the profile
     */
    boolean isAlt(UUID alt);

    /**
     * @param alt The alt to add
     */
    void addAlt(Alt alt);

    /**
     * @param alt The alt to remove
     */
    void removeAlt(UUID alt);

    /**
     * @param ip The ip to check
     * @return The alts matching the ip
     */
    Collection<Alt> getMatchingAlts(String ip);

    /**
     * Refreshes the alts of the profile
     */
    void refresh();
}
