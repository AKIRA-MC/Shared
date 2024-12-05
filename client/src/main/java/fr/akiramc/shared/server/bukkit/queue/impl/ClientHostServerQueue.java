package fr.akiramc.shared.server.bukkit.queue.impl;

import fr.akiramc.shared.API;
import fr.akiramc.shared.server.bukkit.impl.mode.ModeServerData;
import fr.akiramc.shared.server.bukkit.impl.mode.uhc.UHCServerData;
import fr.akiramc.shared.server.bukkit.queue.ClientServerQueue;
import lombok.Getter;

@Getter
public class ClientHostServerQueue extends ClientServerQueue implements HostServerQueue {
    private final String modeId;
    private final String id;

    public ClientHostServerQueue(String modeId, String id) {
        super();
        this.modeId = modeId;
        this.id = id;
    }

    @Override
    public ModeServerData getServerData() {
        return (ModeServerData) API.getServerHandler().getServer(this.id);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        ClientHostServerQueue that = (ClientHostServerQueue) o;
        return id.equals(that.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}
