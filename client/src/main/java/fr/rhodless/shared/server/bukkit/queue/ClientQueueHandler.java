package fr.rhodless.shared.server.bukkit.queue;

import fr.rhodless.shared.ClientAPI;
import fr.rhodless.shared.server.bukkit.queue.impl.GameServerQueue;
import fr.rhodless.shared.server.bukkit.queue.impl.UHCServerQueue;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Getter
public class ClientQueueHandler implements QueueHandler {

    private final ClientAPI api;

    private final List<ServerQueue> queues = new ArrayList<>();

    public ClientQueueHandler(ClientAPI clientAPI) {
        this.api = clientAPI;
    }

    @Override
    public List<GameServerQueue> getGameQueues() {
        List<GameServerQueue> gameQueues = new ArrayList<>();

        for (ServerQueue queue : this.queues) {
            if (queue instanceof GameServerQueue) {
                gameQueues.add((GameServerQueue) queue);
            }
        }

        return gameQueues;
    }

    @Override
    public List<UHCServerQueue> getUHCQueues() {
        List<UHCServerQueue> uhcQueues = new ArrayList<>();

        for (ServerQueue queue : this.queues) {
            if (queue instanceof UHCServerQueue) {
                uhcQueues.add((UHCServerQueue) queue);
            }
        }

        return uhcQueues;
    }

    @Override
    public ServerQueue getQueue(String id) {
        for (ServerQueue queue : this.queues) {
            if (queue.getId().equals(id)) {
                return queue;
            }
        }

        return null;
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
    public boolean isInUHCQueue(UUID player) {
        return this.getUHCQueue(player) != null;
    }

    @Override
    public boolean isInGameQueue(UUID player) {
        return this.getGameQueue(player) != null;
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
}
