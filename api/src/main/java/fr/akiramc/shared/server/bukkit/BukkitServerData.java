package fr.akiramc.shared.server.bukkit;

import fr.akiramc.shared.server.ServerData;
import fr.akiramc.shared.server.ServerType;

public interface BukkitServerData extends ServerData {
    @Override
    default ServerType getServerType() {
        return ServerType.BUKKIT;
    }
}
