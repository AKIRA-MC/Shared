package fr.rhodless.shared.server.bukkit;

import fr.rhodless.shared.server.ClientServerData;
import fr.rhodless.shared.server.ServerType;
import lombok.NoArgsConstructor;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;

@NoArgsConstructor
public abstract class ClientBukkitServerData extends ClientServerData implements BukkitServerData {
    protected BukkitServerType bukkitServerType;

    public ClientBukkitServerData(String id, String name, ServerType serverType, int port, int onlinePlayers, int maxPlayers, long lastUpdate, long firstUpdate, BukkitServerType bukkitServerType) {
        super(id, name, serverType, port, onlinePlayers, maxPlayers, lastUpdate, firstUpdate);

        this.bukkitServerType = bukkitServerType;
    }
}
