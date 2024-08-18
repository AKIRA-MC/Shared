package fr.akiramc.shared.server.bukkit.impl.game;

import com.google.gson.annotations.Expose;
import fr.akiramc.shared.server.ServerType;
import fr.akiramc.shared.server.bukkit.BukkitServerType;
import fr.akiramc.shared.server.bukkit.ClientBukkitServerData;
import lombok.Getter;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

@Getter
public class ClientGameServerData extends ClientBukkitServerData implements GameServerData {
    private final MiniGameGameMode gameMode;
    private final MiniGameGameState gameState;

    private final String hostName;
    private final UUID hostUniqueId;

    private final List<String> whitelist;

    public ClientGameServerData(String id, String name, String serverId, ServerType serverType, String ip, int port, int onlinePlayers, int maxPlayers,
                                long lastUpdate, long firstUpdate, BukkitServerType bukkitServerType, MiniGameGameMode gameMode,
                                MiniGameGameState gameState, String hostName, UUID hostUniqueId, List<String> whitelist) {
        super(id, name, serverId, serverType, ip, port, onlinePlayers, maxPlayers, lastUpdate, firstUpdate, bukkitServerType);

        this.gameMode = gameMode;
        this.gameState = gameState;

        this.hostName = hostName;
        this.hostUniqueId = hostUniqueId;

        this.whitelist = whitelist;
    }

    @Override
    public boolean isHostedGame() {
        return hostUniqueId != null;
    }

    @Override
    public Collection<String> getWhitelist() {
        return Collections.unmodifiableCollection(whitelist);
    }
}
