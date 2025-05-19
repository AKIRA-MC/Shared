package fr.akiramc.shared.server.bukkit.impl.uhc;

import fr.akiramc.shared.mode.impl.ClientUHCMode;
import fr.akiramc.shared.mode.impl.uhc.UHCMode;
import fr.akiramc.shared.server.ServerType;
import fr.akiramc.shared.server.bukkit.BukkitServerType;
import fr.akiramc.shared.server.bukkit.ClientBukkitServerData;
import fr.akiramc.shared.server.bukkit.impl.mode.ModeStatus;
import fr.akiramc.shared.server.bukkit.impl.mode.uhc.UHCBlacklist;
import fr.akiramc.shared.server.bukkit.impl.mode.uhc.UHCServerData;
import lombok.Getter;

import java.util.*;

@Getter
public class ClientUHCServerData extends ClientBukkitServerData implements UHCServerData {
    private final String customName;

    private final ClientUHCMode gameMode;
    private final ModeStatus status;

    private final String hostName;
    private final UUID hostUniqueId;

    private final boolean spectator;

    private final int gameDuration;
    private final int timeUntilPvP;
    private final int timeUntilBorder;
    private final int borderSize;

    private final boolean whitelisted;
    private final boolean privateServer;

    private final List<String> whitelist;
    private final List<String> scenarios;
    private final List<UUID> players;

    private final Map<UUID, ClientUHCBlacklist> blacklist;

    public ClientUHCServerData(String id, UUID creator, String name, String serverId, ServerType serverType, String ip, int port, int onlinePlayers, int maxPlayers,
                               long lastUpdate, long firstUpdate, BukkitServerType bukkitServerType, String customName, UHCMode gameMode,
                               ModeStatus status, String hostName, UUID hostUniqueId, boolean spectator, int gameDuration,
                               int timeUntilPvP, int timeUntilBorder, int borderSize, boolean whitelisted, boolean privateServer,
                               List<String> whitelist, List<String> scenarios, List<UUID> players, Map<UUID, ClientUHCBlacklist> blacklist) {
        super(id, creator, name, serverId, serverType, ip, port, onlinePlayers, maxPlayers, lastUpdate, firstUpdate, bukkitServerType);
        this.customName = customName;
        this.gameMode = (ClientUHCMode) gameMode;
        this.status = status;
        this.hostName = hostName;
        this.hostUniqueId = hostUniqueId;
        this.spectator = spectator;
        this.gameDuration = gameDuration;
        this.timeUntilPvP = timeUntilPvP;
        this.timeUntilBorder = timeUntilBorder;
        this.borderSize = borderSize;
        this.whitelisted = whitelisted;
        this.privateServer = privateServer;
        this.whitelist = whitelist;
        this.scenarios = scenarios;
        this.players = players;
        this.blacklist = blacklist;
    }

    @Override
    public Collection<UUID> getPlayers() {
        return Collections.unmodifiableCollection(players);
    }

    @Override
    public Collection<String> getWhitelist() {
        return Collections.unmodifiableCollection(whitelist);
    }

    @Override
    public Collection<String> getScenarios() {
        return Collections.unmodifiableCollection(scenarios);
    }

    @Override
    public Map<UUID, UHCBlacklist> getBlacklist() {
        return Collections.unmodifiableMap(blacklist);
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
