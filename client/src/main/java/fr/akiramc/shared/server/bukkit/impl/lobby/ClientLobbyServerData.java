package fr.akiramc.shared.server.bukkit.impl.lobby;

import fr.akiramc.shared.API;
import fr.akiramc.shared.rank.Rank;
import fr.akiramc.shared.server.ServerType;
import fr.akiramc.shared.server.bukkit.BukkitServerType;
import fr.akiramc.shared.server.bukkit.ClientBukkitServerData;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Getter
@NoArgsConstructor
public class ClientLobbyServerData extends ClientBukkitServerData implements LobbyServerData {
    private Map<UUID, String> stringPlayersRank;

    public ClientLobbyServerData(String id, UUID creator, String name, String serverId, ServerType serverType, String ip, int port, int onlinePlayers, int maxPlayers,
                                 long lastUpdate, long firstUpdate, BukkitServerType bukkitServerType, Map<UUID, String> playersRank) {
        super(id, creator, name, serverId, serverType, ip, port, onlinePlayers, maxPlayers, lastUpdate, firstUpdate, bukkitServerType);

        this.stringPlayersRank = playersRank;
    }

    @Override
    public Map<UUID, Rank> getPlayersRank() {
        Map<UUID, Rank> playersRank = new HashMap<>();

        for (Map.Entry<UUID, String> entry : this.stringPlayersRank.entrySet()) {
            playersRank.put(entry.getKey(), API.getRankHandler().getRank(entry.getValue()));
        }

        return playersRank;
    }
}
