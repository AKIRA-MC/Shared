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
