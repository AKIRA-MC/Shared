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
    protected UUID creator;
    protected String name;
    protected String serverId;
    protected ServerType serverType;
    protected String ip;
    protected int port;
    protected int onlinePlayers;
    protected int maxPlayers;
    protected long lastUpdate;
    protected long firstUpdate;

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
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
