package fr.akiramc.shared.server.bukkit.queue.impl;

import fr.akiramc.shared.API;
import fr.akiramc.shared.server.ServerData;
import fr.akiramc.shared.server.ServerType;
import fr.akiramc.shared.server.bukkit.impl.game.GameServerData;
import fr.akiramc.shared.server.bukkit.impl.game.MiniGameGameState;
import fr.akiramc.shared.server.bukkit.queue.ClientServerQueue;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class ClientGameServerQueue extends ClientServerQueue implements GameServerQueue {
    private final String id;
    private boolean serverInCreation = false;

    public ClientGameServerQueue(String group) {
        super();
        this.id = group;
    }

    @Override
    public List<GameServerData> getServers() {
        List<GameServerData> servers = new ArrayList<>();

        for (ServerData server : API.getServerHandler().getServers(ServerType.BUKKIT)) {
            if (server instanceof GameServerData gameServer) {

                if (gameServer.getGameMode().getServiceName().equals(this.id)) {
                    servers.add(gameServer);
                }
            }
        }

        return servers;
    }

    @Override
    public boolean shouldCreateServer() {
        if (this.getSize() < 2) {
            return false;
        }

        List<GameServerData> servers = getServers();
        boolean shouldCreate = true;

        for (GameServerData server : servers) {
            if (server.getGameState() != MiniGameGameState.WAITING && server.getGameState() != MiniGameGameState.STARTING) {
                continue;
            }

            if (server.isHostedGame()) {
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
