package fr.akiramc.shared.server.bukkit.queue;

import fr.akiramc.shared.ClientAPI;
import fr.akiramc.shared.mode.impl.MiniGameMode;
import fr.akiramc.shared.server.bukkit.queue.impl.GameServerQueue;
import fr.akiramc.shared.server.bukkit.queue.impl.HostServerQueue;
import fr.akiramc.shared.server.protocol.queue.AddPlayerGameQueuePacket;
import fr.akiramc.shared.server.protocol.queue.AddPlayerHostQueuePacket;
import lombok.Getter;

import java.util.*;

@Getter
public class ClientQueueHandler implements QueueHandler {

    private final ClientAPI api;

    private final Map<String, ServerQueue> queueMap = new HashMap<>();

    public ClientQueueHandler(ClientAPI clientAPI) {
        this.api = clientAPI;
    }

    @Override
    public List<ServerQueue> getQueues() {
        if (this.queueMap.isEmpty()) {
            return new ArrayList<>();
        }

        return new ArrayList<>(this.queueMap.values());
    }

    @Override
    public void removeQueue(String id) {
        this.queueMap.remove(id);
    }

    @Override
    public List<GameServerQueue> getGameQueues() {
        List<GameServerQueue> gameQueues = new ArrayList<>();

        for (ServerQueue queue : getQueues()) {
            if (queue instanceof GameServerQueue) {
                gameQueues.add((GameServerQueue) queue);
            }
        }

        return gameQueues;
    }

    @Override
    public List<HostServerQueue> getHostQueues() {
        List<HostServerQueue> hostQueues = new ArrayList<>();

        for (ServerQueue queue : getQueues()) {
            if (queue instanceof HostServerQueue) {
                hostQueues.add((HostServerQueue) queue);
            }
        }

        return hostQueues;
    }

    @Override
    public ServerQueue getQueue(String id) {
        return queueMap.get(id);
    }

    @Override
    public HostServerQueue getHostQueue(UUID player) {
        for (HostServerQueue queue : this.getHostQueues()) {
            if (queue.isQueued(player)) {
                return queue;
            }
        }

        return null;
    }

    @Override
    public GameServerQueue getGameQueue(UUID player) {
        for (GameServerQueue queue : this.getGameQueues()) {
            if (queue.isQueued(player)) {
                return queue;
            }
        }

        return null;
    }

    @Override
    public boolean isInHostQueue(UUID playerId) {
        return this.getHostQueue(playerId) != null;
    }

    @Override
    public boolean isInGameQueue(UUID player) {
        return this.getGameQueue(player) != null;
    }

    @Override
    public void addPlayerHostQueue(UUID player, String serverId) {
        api.getProtocolHandler().sendPacket(new AddPlayerHostQueuePacket(player, serverId));
    }

    @Override
    public void addPlayerGameQueue(UUID player, MiniGameMode gameMode) {
        api.getProtocolHandler().sendPacket(new AddPlayerGameQueuePacket(player, gameMode.getServiceName()));
    }

    @Override
    public List<ServerQueue> getQueues(UUID player) {
        List<ServerQueue> playerQueues = new ArrayList<>();

        if (this.isInHostQueue(player)) {
            playerQueues.add(this.getHostQueue(player));
        }

        if (this.isInGameQueue(player)) {
            playerQueues.add(this.getGameQueue(player));
        }

        return playerQueues;
    }

    @Override
    public void addQueue(ServerQueue queue) {
        this.queueMap.put(queue.getId(), queue);
    }
}
