package fr.rhodless.shared.server.bukkit.impl.lobby;

import fr.rhodless.shared.rank.Rank;
import fr.rhodless.shared.server.bukkit.BukkitServerData;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public interface LobbyServerData extends BukkitServerData {
    Map<UUID, Rank> getPlayersRank();
}
