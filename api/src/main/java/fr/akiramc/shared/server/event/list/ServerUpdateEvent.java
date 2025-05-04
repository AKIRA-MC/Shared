package fr.akiramc.shared.server.event.list;

import fr.akiramc.shared.server.ServerData;
import fr.akiramc.shared.server.event.ServerEvent;

public class ServerUpdateEvent extends ServerEvent {
    public ServerUpdateEvent(ServerData serverData) {
        super(serverData);
    }
}
