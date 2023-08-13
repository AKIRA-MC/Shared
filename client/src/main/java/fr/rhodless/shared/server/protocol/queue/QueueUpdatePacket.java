package fr.rhodless.shared.server.protocol.queue;

import fr.rhodless.shared.protocol.Packet;
import fr.rhodless.shared.server.bukkit.queue.impl.ClientGameServerQueue;
import fr.rhodless.shared.server.bukkit.queue.impl.ClientUHCServerQueue;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.List;

@Getter
@RequiredArgsConstructor
public class QueueUpdatePacket implements Packet {
    private final List<ClientGameServerQueue> gameServerQueues;
    private final List<ClientUHCServerQueue> uhcServerQueues;
}
