package fr.akiramc.shared.server.bukkit.queue.impl;

import fr.akiramc.shared.server.bukkit.queue.ServerQueue;
import fr.akiramc.shared.server.bukkit.impl.game.GameServerData;

import java.util.List;

public interface GameServerQueue extends ServerQueue {

    List<GameServerData> getServers();

    boolean shouldCreateServer();
}
