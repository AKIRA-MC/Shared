package fr.akiramc.shared.server.bukkit;

import fr.akiramc.shared.server.ClientServerData;
import fr.akiramc.shared.server.ServerType;
import lombok.NoArgsConstructor;

@NoArgsConstructor
public abstract class ClientBukkitServerData extends ClientServerData implements BukkitServerData {
    protected BukkitServerType bukkitServerType;

    public ClientBukkitServerData(String id, String name, String serverId, ServerType serverType, int port, int onlinePlayers, int maxPlayers,
                                  long lastUpdate, long firstUpdate, BukkitServerType bukkitServerType) {
        super(id, name, serverId, serverType, port, onlinePlayers, maxPlayers, lastUpdate, firstUpdate);

        this.bukkitServerType = bukkitServerType;
    }
}
