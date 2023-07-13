package fr.rhodless.shared.server.bukkit;

import fr.rhodless.shared.server.ServerData;
import fr.rhodless.shared.server.ServerType;

public interface BukkitServerData extends ServerData {
    @Override
    default ServerType getServerType() {
        return ServerType.BUKKIT;
    }
}
