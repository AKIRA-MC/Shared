package fr.akiramc.shared.server.bukkit.impl.game;

import fr.akiramc.shared.server.bukkit.BukkitServerData;

import java.util.Collection;
import java.util.UUID;

public interface GameServerData extends BukkitServerData {
    MiniGameGameMode getGameMode();

    MiniGameGameState getGameState();

    String getHostName();

    UUID getHostUniqueId();

    boolean isHostedGame();

    Collection<String> getWhitelist();
}
