package fr.akiramc.shared.server.bukkit.impl.uhc;

import java.util.UUID;

public interface UHCBlacklist {
    /**
     * @return The unique identifier of the player
     */
    UUID getUniqueId();

    /**
     * @return The reason for the blacklist
     */
    String getReason();

    /**
     * @return The time the player was blacklisted in milliseconds
     */
    long getExecutedAt();
}
