package fr.akiramc.shared.server.bukkit.queue.impl;

import fr.akiramc.shared.server.bukkit.impl.uhc.UHCServerData;
import fr.akiramc.shared.server.bukkit.queue.ServerQueue;

public interface UHCServerQueue extends ServerQueue {
    /**
     * @return The UHC server data of the queue
     */
    UHCServerData getServerData();
}
