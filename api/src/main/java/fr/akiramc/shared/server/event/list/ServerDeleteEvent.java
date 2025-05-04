package fr.akiramc.shared.server.event.list;

import fr.akiramc.shared.server.ServerData;
import fr.akiramc.shared.server.event.ServerEvent;

public class ServerDeleteEvent extends ServerEvent {
    public ServerDeleteEvent(ServerData serverData) {
        super(serverData);
    }
}
