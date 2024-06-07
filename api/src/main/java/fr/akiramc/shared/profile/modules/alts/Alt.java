package fr.akiramc.shared.profile.modules.alts;

import java.util.UUID;

public interface Alt {
    /**
     * @return The unique id of the alt
     */
    UUID getUniqueId();

    /**
     * @return The matched ip of the alt
     */
    String getMatchedIp();

    /**
     * @return The matched name of the alt
     */
    long getMatchedTime();
}
