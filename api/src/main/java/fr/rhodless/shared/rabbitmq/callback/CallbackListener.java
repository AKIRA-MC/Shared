package fr.rhodless.shared.rabbitmq.callback;

import fr.rhodless.shared.rabbitmq.PacketListener;

/**
 * @author Hugo
 */
public abstract class CallbackListener<T extends CallbackPacket> extends PacketListener<T> {
    public CallbackListener(Class<T> clazz) {
        super(clazz);
    }

    @Override
    public void onReceive(T packet) {
    }

    public abstract String getResult(T packet);
}
