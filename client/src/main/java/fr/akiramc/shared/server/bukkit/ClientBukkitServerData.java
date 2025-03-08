package fr.akiramc.shared.server.bukkit;

import fr.akiramc.shared.server.ClientServerData;
import fr.akiramc.shared.server.ServerType;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.UUID;

@NoArgsConstructor
@Getter
public abstract class ClientBukkitServerData extends ClientServerData implements BukkitServerData {
    protected BukkitServerType bukkitServerType;

    public ClientBukkitServerData(String id, UUID creator, String name, String serverId, ServerType serverType, String ip, int port, int onlinePlayers, int maxPlayers,
                                  long lastUpdate, long firstUpdate, BukkitServerType bukkitServerType) {
        super(id, creator, name, serverId, serverType, ip, port, onlinePlayers, maxPlayers, lastUpdate, firstUpdate);

        this.bukkitServerType = bukkitServerType;
    }

    @Override
    public String toString() {
        return "ClientBukkitServerData{" +
                "bukkitServerType=" + bukkitServerType +
                ", id='" + id + '\'' +
                ", creator=" + creator +
                ", name='" + name + '\'' +
                ", serverId='" + serverId + '\'' +
                ", serverType=" + serverType +
                ", ip='" + ip + '\'' +
                ", port=" + port +
                ", onlinePlayers=" + onlinePlayers +
                ", maxPlayers=" + maxPlayers +
                ", lastUpdate=" + lastUpdate +
                ", firstUpdate=" + firstUpdate +
                '}';
    }
}

