package fr.rhodless.shared.server.bukkit.queue.impl;

import fr.rhodless.shared.server.bukkit.impl.game.GameServerData;
import fr.rhodless.shared.server.bukkit.queue.ServerQueue;

import java.util.List;

public interface GameServerQueue extends ServerQueue {

    List<GameServerData> getServers();

    boolean shouldCreateServer();
}
