package fr.rhodless.shared.server.bukkit.impl.game;

import fr.rhodless.shared.server.bukkit.BukkitServerData;

public interface GameServerData extends BukkitServerData {

    MiniGameGameMode getGameMode();

    MiniGameGameState getGameState();

}
