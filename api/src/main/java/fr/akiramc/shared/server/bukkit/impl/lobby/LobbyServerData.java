package fr.akiramc.shared.server.bukkit.impl.lobby;

import fr.akiramc.shared.rank.Rank;
import fr.akiramc.shared.server.bukkit.BukkitServerData;

import java.util.Map;
import java.util.UUID;

/**
 * Represents the data of a lobby server
 */
public interface LobbyServerData extends BukkitServerData {
    /**
     * Returns the current players online and their ranks
     *
     * @return The current players online and their ranks
     */
    Map<UUID, Rank> getPlayersRank();
}
