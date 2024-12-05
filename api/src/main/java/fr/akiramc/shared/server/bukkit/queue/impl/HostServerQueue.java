package fr.akiramc.shared.server.bukkit.queue.impl;

import fr.akiramc.shared.server.bukkit.impl.mode.ModeServerData;
import fr.akiramc.shared.server.bukkit.impl.mode.uhc.UHCServerData;

/**
 * Represents a Host server queue
 */
public interface HostServerQueue extends ModeServerQueue {
    /**
     * Get the Mode server data of the queue
     *
     * @return The Mode server data of the queue
     */
    ModeServerData getServerData();
}
