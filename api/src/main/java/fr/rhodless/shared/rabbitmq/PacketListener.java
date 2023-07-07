package fr.rhodless.shared.rabbitmq;

/**
 * @author Hugo
 */
public abstract class PacketListener<T extends Packet> {
    private final Class<T> clazz;

    public PacketListener(Class<T> clazz) {
        this.clazz = clazz;
    }

    /**
     * Called when the packet is received.
     *
     * @param packet The packet that was sent.
     */
    public abstract void onReceive(T packet);

    public Class<T> getClazz() {
        return clazz;
    }
}
