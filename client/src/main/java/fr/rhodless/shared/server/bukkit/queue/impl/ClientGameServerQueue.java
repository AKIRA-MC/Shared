package fr.rhodless.shared.server.bukkit.queue.impl;

import fr.rhodless.shared.API;
import fr.rhodless.shared.server.ServerData;
import fr.rhodless.shared.server.ServerType;
import fr.rhodless.shared.server.bukkit.impl.game.GameServerData;
import fr.rhodless.shared.server.bukkit.impl.game.MiniGameGameState;
import fr.rhodless.shared.server.bukkit.queue.ClientServerQueue;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
public class ClientGameServerQueue extends ClientServerQueue implements GameServerQueue {

    @Setter
    private boolean serverInCreation = false;
    private final String id;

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

            if (server.getOnlinePlayers() >= server.getMaxPlayers()) {
                continue;
            }

            shouldCreate = false;
        }

        return shouldCreate;
    }
}
