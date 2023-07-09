package fr.rhodless.shared.protocol.callback;

import fr.rhodless.shared.protocol.PacketListener;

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
