package fr.akiramc.shared.server.bukkit.impl.game;

import fr.akiramc.shared.server.ServerType;
import fr.akiramc.shared.server.bukkit.BukkitServerType;
import fr.akiramc.shared.server.bukkit.ClientBukkitServerData;
import lombok.Getter;

import java.util.UUID;

@Getter
public class ClientGameServerData extends ClientBukkitServerData implements GameServerData {
    private final MiniGameGameMode gameMode;
    private final MiniGameGameState gameState;

    public ClientGameServerData(String id, UUID creator, String name, String serverId, ServerType serverType, String ip, int port, int onlinePlayers, int maxPlayers,
                                long lastUpdate, long firstUpdate, BukkitServerType bukkitServerType, MiniGameGameMode gameMode,
                                MiniGameGameState gameState) {
        super(id, creator, name, serverId, serverType, ip, port, onlinePlayers, maxPlayers, lastUpdate, firstUpdate, bukkitServerType);

        this.gameMode = gameMode;
        this.gameState = gameState;
    }
}
