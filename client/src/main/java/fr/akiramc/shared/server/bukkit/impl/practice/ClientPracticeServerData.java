package fr.akiramc.shared.server.bukkit.impl.practice;

import fr.akiramc.shared.server.ServerType;
import fr.akiramc.shared.server.bukkit.BukkitServerType;
import fr.akiramc.shared.server.bukkit.ClientBukkitServerData;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Getter
@NoArgsConstructor
public class ClientPracticeServerData extends ClientBukkitServerData implements PracticeServerData {
    public ClientPracticeServerData(String id, UUID creator, String name, String serverId, ServerType serverType, String ip, int port, int onlinePlayers, int maxPlayers,
                                    long lastUpdate, long firstUpdate, BukkitServerType bukkitServerType) {
        super(id, creator, name, serverId, serverType, ip, port, onlinePlayers, maxPlayers, lastUpdate, firstUpdate, bukkitServerType);
    }
}
