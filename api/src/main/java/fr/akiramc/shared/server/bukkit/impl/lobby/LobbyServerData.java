package fr.akiramc.shared.server.bukkit.impl.lobby;

import fr.akiramc.shared.rank.Rank;
import fr.akiramc.shared.server.bukkit.BukkitServerData;

import java.util.Map;
import java.util.UUID;

public interface LobbyServerData extends BukkitServerData {
    /**
     * @return The current players online and their ranks
     */
    Map<UUID, Rank> getPlayersRank();
}
