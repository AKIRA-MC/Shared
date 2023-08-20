package fr.rhodless.shared.server.bukkit.queue;

import lombok.Getter;
import lombok.Setter;

import java.util.PriorityQueue;
import java.util.UUID;

@Getter
@Setter
public abstract class ClientServerQueue implements ServerQueue {
    private long lastUpdate;
    private final PriorityQueue<ClientQueuePlayer> players = new PriorityQueue<>(ClientQueuePlayer::compareTo);

    public ClientServerQueue() {
        this.lastUpdate = System.currentTimeMillis();
    }

    @Override
    public void addPlayer(UUID player) {
        this.players.add(new ClientQueuePlayer(player));
    }

    @Override
    public PriorityQueue<QueuePlayer> getPlayers() {
        return new PriorityQueue<>(players);
    }

    @Override
    public QueuePlayer pollPlayer() {
        return this.players.poll();
    }

    @Override
    public void removePlayer(UUID player) {
        this.players.removeIf(queuePlayer -> queuePlayer.getUuid().equals(player));
    }

    @Override
    public int getSize() {
        return this.players.size();
    }

    @Override
    public boolean isQueued(UUID player) {
        for (QueuePlayer queuePlayer : this.players) {
            if (queuePlayer.getUuid().equals(player)) {
                return true;
            }
        }

        return false;
    }

    @Override
    public int getPosition(UUID player) {
        PriorityQueue<QueuePlayer> queue = new PriorityQueue<>(players);
        
        for (int i = 0; i < players.size(); i++) {
            QueuePlayer queuePlayer = queue.poll();

            if (queuePlayer != null && queuePlayer.getUuid().equals(player)) {
                return i + 1;
            }
        }

        return -1;
    }
}
