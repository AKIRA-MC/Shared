package fr.akiramc.shared.server.bukkit.impl.game;

import fr.akiramc.shared.server.bukkit.BukkitServerData;

public interface GameServerData extends BukkitServerData {
    MiniGameGameMode getGameMode();

    MiniGameGameState getGameState();
}
