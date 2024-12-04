package fr.akiramc.shared.server.bukkit.queue.impl;

import fr.akiramc.shared.server.bukkit.impl.mode.uhc.UHCServerData;
import fr.akiramc.shared.server.bukkit.queue.ServerQueue;

/**
 * Represents a UHC server queue
 */
public interface UHCServerQueue extends ModeServerQueue {
    /**
     * Get the UHC server data of the queue
     *
     * @return The UHC server data of the queue
     */
    UHCServerData getServerData();
}
