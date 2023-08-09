package fr.rhodless.shared.server.bukkit.queue.impl;

import fr.rhodless.shared.server.bukkit.impl.uhc.UHCServerData;
import fr.rhodless.shared.server.bukkit.queue.ServerQueue;

public interface UHCServerQueue extends ServerQueue {

    UHCServerData getServerData();

}
