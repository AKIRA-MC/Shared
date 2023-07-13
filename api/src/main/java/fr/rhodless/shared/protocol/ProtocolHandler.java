package fr.rhodless.shared.protocol;

public interface ProtocolHandler {
    void registerAdapter(Class<? extends Packet> clazz, PacketListener listener);

    void sendPacket(Packet packet);
}
