package fr.akiramc.shared.server.event;

import fr.akiramc.shared.event.Event;
import fr.akiramc.shared.server.ServerData;

public abstract class ServerEvent extends Event {
    private final ServerData serverData;

    public ServerEvent(ServerData serverData) {
        this.serverData = serverData;
    }

    public ServerData getServerData() {
        return serverData;
    }
}
