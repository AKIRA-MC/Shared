package fr.akiramc.shared.server.event.list;

import fr.akiramc.shared.server.ServerData;
import fr.akiramc.shared.server.event.ServerEvent;

public class ServerCreateEvent extends ServerEvent {
    public ServerCreateEvent(ServerData serverData) {
        super(serverData);
    }
}
