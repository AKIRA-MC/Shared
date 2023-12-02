package fr.akiramc.shared.server.bukkit.impl.uhc;

import java.util.UUID;

public interface UHCBlacklist {

    UUID getUniqueId();

    String getReason();

    long getExecutedAt();

}
