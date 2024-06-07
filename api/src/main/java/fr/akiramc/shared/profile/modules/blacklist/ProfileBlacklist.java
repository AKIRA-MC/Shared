package fr.akiramc.shared.profile.modules.blacklist;

import java.util.UUID;

public interface ProfileBlacklist {
    /**
     * @return The unique id of the blacklisted profile
     */
    UUID getUniqueId();

    /**
     * @return The reason of the blacklist
     */
    String getReason();

    /**
     * @return The executed time of the blacklist
     */
    long getExecutedAt();
}
