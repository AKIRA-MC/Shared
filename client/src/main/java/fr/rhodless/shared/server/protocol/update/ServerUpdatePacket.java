package fr.rhodless.shared.server.protocol.update;

import fr.rhodless.shared.ClientAPI;
import fr.rhodless.shared.protocol.Packet;
import fr.rhodless.shared.server.ClientServerData;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.SneakyThrows;

@Getter
@NoArgsConstructor
public class ServerUpdatePacket implements Packet {
    private transient ClientServerData serverData;
    private String data;
    private String className;

    public ServerUpdatePacket(ClientServerData serverData) {
        this.serverData = serverData;

        this.className = serverData.getClass().getName();
        this.data = ClientAPI.getInstance().getProtocolHandler().getGson().toJson(serverData);
    }

    @SneakyThrows
    public ClientServerData getServerData() {
        Class<? extends ClientServerData> clazz = Class.forName(className).asSubclass(ClientServerData.class);

        return ClientAPI.getInstance().getProtocolHandler().getGson().fromJson(data, clazz);
    }
}
