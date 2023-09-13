package fr.akiramc.shared.protocol;

public interface ProtocolHandler {
    void registerTypeAdapter(Class<?> clazz, Object typeAdapter);

    void registerAdapter(Class<? extends Packet> clazz, PacketListener listener);

    void sendPacket(Packet packet);
}