package fr.akiramc.shared.server;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public abstract class ClientServerData implements ServerData {
    protected String id;
    protected String name;
    protected ServerType serverType;
    protected int port;
    protected int onlinePlayers;
    protected int maxPlayers;
    protected long lastUpdate;
    protected long firstUpdate;
}
