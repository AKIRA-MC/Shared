package fr.akiramc.shared.server.bukkit.queue;

import fr.akiramc.shared.ClientAPI;
import fr.akiramc.shared.mode.impl.MiniGameMode;
import fr.akiramc.shared.server.bukkit.queue.impl.GameServerQueue;
import fr.akiramc.shared.server.bukkit.queue.impl.UHCServerQueue;
import fr.akiramc.shared.server.protocol.queue.AddPlayerGameQueuePacket;
import fr.akiramc.shared.server.protocol.queue.AddPlayerUHCQueuePacket;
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
    public List<UHCServerQueue> getUHCQueues() {
        List<UHCServerQueue> uhcQueues = new ArrayList<>();

        for (ServerQueue queue : getQueues()) {
            if (queue instanceof UHCServerQueue) {
                uhcQueues.add((UHCServerQueue) queue);
            }
        }

        return uhcQueues;
    }

    @Override
    public ServerQueue getQueue(String id) {
        return queueMap.get(id);
    }

    @Override
    public UHCServerQueue getUHCQueue(UUID player) {
        for (UHCServerQueue queue : this.getUHCQueues()) {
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
    public boolean isInUHCQueue(UUID playerId) {
        return this.getUHCQueue(playerId) != null;
    }

    @Override
    public boolean isInGameQueue(UUID player) {
        return this.getGameQueue(player) != null;
    }

    @Override
    public void addPlayerUHCQueue(UUID player, String serverId) {
        api.getProtocolHandler().sendPacket(new AddPlayerUHCQueuePacket(player, serverId));
    }

    @Override
    public void addPlayerGameQueue(UUID player, MiniGameMode gameMode) {
        api.getProtocolHandler().sendPacket(new AddPlayerGameQueuePacket(player, gameMode.getServiceName()));
    }

    @Override
    public void addPlayerGameQueue(UUID player, String serverId) {
        api.getProtocolHandler().sendPacket(new AddPlayerGameQueuePacket(player, serverId));
    }

    @Override
    public List<ServerQueue> getQueues(UUID player) {
        List<ServerQueue> playerQueues = new ArrayList<>();

        if (this.isInUHCQueue(player)) {
            playerQueues.add(this.getUHCQueue(player));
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
