package fr.rhodless.shared.server.protocol.queue;

import fr.rhodless.shared.protocol.Packet;
import fr.rhodless.shared.server.bukkit.queue.impl.ClientGameServerQueue;
import fr.rhodless.shared.server.bukkit.queue.impl.ClientUHCServerQueue;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;

@Getter
@AllArgsConstructor
public class QueueUpdatePacket implements Packet {
    private List<ClientGameServerQueue> gameServerQueues;
    private List<ClientUHCServerQueue> uhcServerQueues;
}
