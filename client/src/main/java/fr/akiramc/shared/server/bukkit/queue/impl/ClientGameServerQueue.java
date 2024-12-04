package fr.akiramc.shared.server.bukkit.queue.impl;

import fr.akiramc.shared.API;
import fr.akiramc.shared.server.ServerData;
import fr.akiramc.shared.server.ServerType;
import fr.akiramc.shared.server.bukkit.impl.mode.ModeStatus;
import fr.akiramc.shared.server.bukkit.impl.mode.game.GameServerData;
import fr.akiramc.shared.server.bukkit.queue.ClientServerQueue;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class ClientGameServerQueue extends ClientServerQueue implements GameServerQueue {
    private final String modeId;
    private final String id;
    private boolean shouldCreateServer;
    private boolean serverInCreation = false;

    public ClientGameServerQueue(String modeId, String group, boolean shouldCreateServer) {
        super();
        this.modeId = modeId;
        this.id = group;
        this.shouldCreateServer = shouldCreateServer;
    }

    @Override
    public List<GameServerData> getServers() {
        List<GameServerData> servers = new ArrayList<>();

        for (ServerData server : API.getServerHandler().getServers(ServerType.BUKKIT)) {
            if (server instanceof GameServerData gameServer) {

                if (shouldCreateServer && gameServer.getGameMode().getServiceName().equalsIgnoreCase(this.id)) {
                    servers.add(gameServer);
                } else if (!shouldCreateServer && gameServer.getServerId().equalsIgnoreCase(this.id)) {
                    servers.add(gameServer);
                }
            }
        }

        return servers;
    }

    @Override
    public boolean shouldCreateServer() {
        if (this.getSize() < 2 || !shouldCreateServer) {
            return false;
        }

        List<GameServerData> servers = getServers();
        boolean shouldCreate = true;

        for (GameServerData server : servers) {
            if (server.getStatus() != ModeStatus.WAITING && server.getStatus() != ModeStatus.STARTING) {
                continue;
            }

            if (server.getOnlinePlayers() >= server.getMaxPlayers()) {
                continue;
            }

            shouldCreate = false;
        }

        return shouldCreate;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        ClientGameServerQueue that = (ClientGameServerQueue) o;
        return id.equals(that.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}
