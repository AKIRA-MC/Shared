package fr.rhodless.shared.protocol;

import fr.rhodless.shared.protocol.callback.CallbackHandler;

public interface ProtocolHandler {
    void registerListener(PacketListener<? extends Packet> handler);

    void registerPacket(Class<? extends Packet> packet) throws NoSuchMethodException;

    CallbackHandler getCallback();

    void sendPacket(Packet packet);
}
