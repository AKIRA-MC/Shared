package fr.akiramc.shared.server.bukkit.queue.impl;

import fr.akiramc.shared.API;
import fr.akiramc.shared.server.bukkit.impl.mode.uhc.UHCServerData;
import fr.akiramc.shared.server.bukkit.queue.ClientServerQueue;
import lombok.Getter;

@Getter
public class ClientUHCServerQueue extends ClientServerQueue implements UHCServerQueue {
    private final String modeId;
    private final String id;

    public ClientUHCServerQueue(String modeId, String id) {
        super();
        this.modeId = modeId;
        this.id = id;
    }

    @Override
    public UHCServerData getServerData() {
        return (UHCServerData) API.getServerHandler().getServer(this.id);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        ClientUHCServerQueue that = (ClientUHCServerQueue) o;

        return id.equals(that.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}
