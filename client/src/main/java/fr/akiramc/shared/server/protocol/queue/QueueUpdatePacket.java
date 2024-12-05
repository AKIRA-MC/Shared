package fr.akiramc.shared.server.protocol.queue;

import fr.akiramc.shared.protocol.Packet;
import fr.akiramc.shared.server.bukkit.queue.impl.ClientGameServerQueue;
import fr.akiramc.shared.server.bukkit.queue.impl.ClientHostServerQueue;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.List;

@Getter
@RequiredArgsConstructor
public class QueueUpdatePacket implements Packet {
    private final List<ClientGameServerQueue> gameServerQueues;
    private final List<ClientHostServerQueue> hostServerQueues;
}
