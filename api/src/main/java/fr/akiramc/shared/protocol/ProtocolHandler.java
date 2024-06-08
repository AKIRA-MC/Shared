package fr.akiramc.shared.protocol;

import fr.akiramc.shared.API;

/**
 * Represents a protocol handler that can be used to send and receive packets.
 *
 * @see API#getProtocolHandler()
 */
public interface ProtocolHandler {
    /**
     * This method registers a type adapter for a specific class.
     * Since the protocol handler uses gson to serialize and deserialize,
     * this method allows you to register custom type adapters.
     *
     * @param clazz       The class to register the type adapter for
     * @param typeAdapter The type adapter to register
     */
    void registerTypeAdapter(Class<?> clazz, Object typeAdapter);

    /**
     * This method registers a packet listener for a specific packet class.
     * When a packet is received, the protocol handler will call the
     * packet listener that is registered for that packet.
     *
     * @param clazz    The class of the packet
     * @param listener The listener to register
     * @see IncomingPacketHandler The annotation that is used to identify packet listeners
     */
    void registerAdapter(Class<? extends Packet> clazz, PacketListener listener);

    void sendPacket(Packet packet);
}