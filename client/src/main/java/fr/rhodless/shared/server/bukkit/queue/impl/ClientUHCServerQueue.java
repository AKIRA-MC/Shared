package fr.rhodless.shared.server.bukkit.queue.impl;

import fr.rhodless.shared.API;
import fr.rhodless.shared.server.bukkit.queue.ClientServerQueue;
import fr.rhodless.shared.server.bukkit.impl.uhc.UHCServerData;
import lombok.Getter;

@Getter
public class ClientUHCServerQueue extends ClientServerQueue implements UHCServerQueue {

    private final String id;

    public ClientUHCServerQueue(String id) {
        super();
        this.id = id;
    }

    @Override
    public UHCServerData getServerData() {
        return (UHCServerData) API.getServerHandler().getServer(this.id);
    }
}
