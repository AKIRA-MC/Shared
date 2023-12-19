package fr.akiramc.shared.server.bukkit.impl.uhc;

import com.google.gson.annotations.Expose;
import fr.akiramc.shared.server.ServerType;
import fr.akiramc.shared.server.bukkit.BukkitServerType;
import fr.akiramc.shared.server.bukkit.ClientBukkitServerData;
import lombok.Getter;

import java.util.*;

@Getter
public class ClientUHCServerData extends ClientBukkitServerData implements UHCServerData {
    @Expose
    private final String customName;

    @Expose
    private final UHCGameMode gameMode;

    @Expose
    private final UHCStatus status;

    @Expose
    private final String hostName;

    @Expose
    private final UUID hostUniqueId;

    @Expose
    private final boolean spectator;

    @Expose
    private final int gameDuration;

    @Expose
    private final int timeUntilPvP;

    @Expose
    private final int timeUntilBorder;

    @Expose
    private final int borderSize;

    @Expose
    private final boolean whitelisted;

    @Expose
    private final List<String> whitelist;

    @Expose
    private final List<String> scenarios;

    @Expose
    private final List<UUID> players;

    @Expose
    private final Map<UUID, ClientUHCBlacklist> blacklist;

    public ClientUHCServerData(String id, String name, ServerType serverType, int port, int onlinePlayers, int maxPlayers, long lastUpdate,
                               long firstUpdate, BukkitServerType bukkitServerType, String customName, UHCGameMode gameMode,
                               UHCStatus status, String hostName, UUID hostUniqueId, boolean spectator, int gameDuration,
                               int timeUntilPvP, int timeUntilBorder, int borderSize, boolean whitelisted, List<String> whitelist,
                               List<String> scenarios, List<UUID> players, Map<UUID, ClientUHCBlacklist> blacklist) {
        super(id, name, serverType, port, onlinePlayers, maxPlayers, lastUpdate, firstUpdate, bukkitServerType);
        this.customName = customName;
        this.gameMode = gameMode;
        this.status = status;
        this.hostName = hostName;
        this.hostUniqueId = hostUniqueId;
        this.spectator = spectator;
        this.gameDuration = gameDuration;
        this.timeUntilPvP = timeUntilPvP;
        this.timeUntilBorder = timeUntilBorder;
        this.borderSize = borderSize;
        this.whitelisted = whitelisted;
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
}
