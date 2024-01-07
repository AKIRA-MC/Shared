package fr.akiramc.shared.server;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public abstract class ClientServerData implements ServerData {
    protected String id;
    protected String name;
    protected String serverId;
    protected ServerType serverType;
    protected int port;
    protected int onlinePlayers;
    protected int maxPlayers;
    protected long lastUpdate;
    protected long firstUpdate;

    public ClientServerData(String id, String name, ServerType serverType, int port, int onlinePlayers, int maxPlayers,
                            long lastUpdate, long firstUpdate) {
        this.id = id;
        this.name = name;
        this.serverId = UUID.randomUUID().toString().substring(0, 8);
        this.serverType = serverType;
        this.port = port;
        this.onlinePlayers = onlinePlayers;
        this.maxPlayers = maxPlayers;
        this.lastUpdate = lastUpdate;
        this.firstUpdate = firstUpdate;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        ClientServerData that = (ClientServerData) o;

        return id.equals(that.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}
