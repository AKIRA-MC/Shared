package fr.akiramc.shared.server.bukkit.impl.practice;

import fr.akiramc.shared.server.ServerType;
import fr.akiramc.shared.server.bukkit.BukkitServerType;
import fr.akiramc.shared.server.bukkit.ClientBukkitServerData;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class ClientPracticeServerData extends ClientBukkitServerData implements PracticeServerData {
    public ClientPracticeServerData(String id, String name, ServerType serverType, int port, int onlinePlayers, int maxPlayers,
                                    long lastUpdate, long firstUpdate, BukkitServerType bukkitServerType) {
        super(id, name, serverType, port, onlinePlayers, maxPlayers, lastUpdate, firstUpdate, bukkitServerType);
    }
}
