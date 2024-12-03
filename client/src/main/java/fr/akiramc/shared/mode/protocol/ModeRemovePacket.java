package fr.akiramc.shared.mode.protocol;

import fr.akiramc.shared.ClientAPI;
import fr.akiramc.shared.mode.ClientMode;
import fr.akiramc.shared.protocol.Packet;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;

@Getter
@RequiredArgsConstructor
public class ModeRemovePacket implements Packet {
    private final String data;
    private final String className;

    public ModeRemovePacket(ClientMode mode) {
        this.className = mode.getClass().getName();
        this.data = ClientAPI.getInstance().getProtocolHandler().getGson().toJson(mode);
    }

    @SneakyThrows
    public ClientMode getMode() {
        Class<? extends ClientMode> clazz = Class.forName(className).asSubclass(ClientMode.class);
        return ClientAPI.getInstance().getProtocolHandler().getGson().fromJson(data, clazz);
    }
}
