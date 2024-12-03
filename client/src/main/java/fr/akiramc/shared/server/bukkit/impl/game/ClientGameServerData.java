package fr.akiramc.shared.server.bukkit.impl.game;

import fr.akiramc.shared.mode.impl.ClientMiniGameMode;
import fr.akiramc.shared.mode.impl.MiniGameMode;
import fr.akiramc.shared.server.ServerType;
import fr.akiramc.shared.server.bukkit.BukkitServerType;
import fr.akiramc.shared.server.bukkit.ClientBukkitServerData;
import fr.akiramc.shared.server.bukkit.impl.mode.ModeStatus;
import fr.akiramc.shared.server.bukkit.impl.mode.game.GameServerData;
import lombok.Getter;

import java.util.List;
import java.util.UUID;

@Getter
public class ClientGameServerData extends ClientBukkitServerData implements GameServerData {
    private final ClientMiniGameMode gameMode;
    private final ModeStatus status;

    private final String hostName;
    private final UUID hostUniqueId;

    private final boolean whitelisted;
    private final boolean privateServer;

    private final List<String> whitelist;
    private final List<UUID> players;

    public ClientGameServerData(String id, UUID creator, String name, String serverId, ServerType serverType, String ip, int port, int onlinePlayers, int maxPlayers,
                                long lastUpdate, long firstUpdate, BukkitServerType bukkitServerType, MiniGameMode gameMode,
                                ModeStatus status, String hostName, UUID hostUniqueId, boolean whitelisted, boolean privateServer,
                                List<String> whitelist, List<UUID> players) {
        super(id, creator, name, serverId, serverType, ip, port, onlinePlayers, maxPlayers, lastUpdate, firstUpdate, bukkitServerType);

        this.gameMode = (ClientMiniGameMode) gameMode;
        this.status = status;
        this.privateServer = privateServer;
        this.hostName = hostName;
        this.hostUniqueId = hostUniqueId;
        this.whitelisted = whitelisted;
        this.whitelist = whitelist;
        this.players = players;
    }

    @Override
    public boolean isWhitelisted(String name) {
        if (hostName.equalsIgnoreCase(name)) {
            return true;
        }
        for (String whitelist : this.whitelist) {
            if (whitelist.equalsIgnoreCase(name)) {
                return true;
            }
        }
        return false;
    }
}
