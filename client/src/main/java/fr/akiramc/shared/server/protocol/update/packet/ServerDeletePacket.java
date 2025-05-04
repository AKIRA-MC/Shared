package fr.akiramc.shared.server.protocol.update.packet;

import fr.akiramc.shared.ClientAPI;
import fr.akiramc.shared.protocol.Packet;
import fr.akiramc.shared.server.ClientServerData;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;

@Getter
@RequiredArgsConstructor
public class ServerDeletePacket implements Packet {
    private String data;
    private String className;

    public ServerDeletePacket(ClientServerData serverData) {
        this.className = serverData.getClass().getName();
        this.data = ClientAPI.getInstance().getProtocolHandler().getGson().toJson(serverData);
    }

    @SneakyThrows
    public ClientServerData getServerData() {
        Class<? extends ClientServerData> clazz = Class.forName(className).asSubclass(ClientServerData.class);

        return ClientAPI.getInstance().getProtocolHandler().getGson().fromJson(data, clazz);
    }
}
