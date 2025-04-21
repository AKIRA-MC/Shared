package fr.akiramc.shared.server.bukkit;

import fr.akiramc.shared.server.ServerData;
import fr.akiramc.shared.server.ServerType;

/**
 * Represents the data of a bukkit server.
 */
public interface BukkitServerData extends ServerData {
    BukkitServerType getBukkitServerType();

    @Override
    default ServerType getServerType() {
        return ServerType.BUKKIT;
    }
}
