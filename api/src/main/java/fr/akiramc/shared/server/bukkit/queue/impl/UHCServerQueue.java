package fr.akiramc.shared.server.bukkit.queue.impl;

import fr.akiramc.shared.server.bukkit.queue.ServerQueue;
import fr.akiramc.shared.server.bukkit.impl.uhc.UHCServerData;

public interface UHCServerQueue extends ServerQueue {

    UHCServerData getServerData();

}
