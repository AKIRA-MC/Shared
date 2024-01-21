package fr.akiramc.shared.server.bukkit.impl.game;

import com.google.gson.annotations.Expose;
import fr.akiramc.shared.server.ServerType;
import fr.akiramc.shared.server.bukkit.BukkitServerType;
import fr.akiramc.shared.server.bukkit.ClientBukkitServerData;
import lombok.Getter;

@Getter
public class ClientGameServerData extends ClientBukkitServerData implements GameServerData {
    private final MiniGameGameMode gameMode;
    private final MiniGameGameState gameState;

    public ClientGameServerData(String id, String name, String serverId, ServerType serverType, int port, int onlinePlayers, int maxPlayers,
                                long lastUpdate, long firstUpdate, BukkitServerType bukkitServerType, MiniGameGameMode gameMode,
                                MiniGameGameState gameState) {
        super(id, name, serverId, serverType, port, onlinePlayers, maxPlayers, lastUpdate, firstUpdate, bukkitServerType);

        this.gameMode = gameMode;
        this.gameState = gameState;
    }
}
