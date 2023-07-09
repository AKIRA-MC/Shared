package fr.rhodless.shared.protocol.callback;

import fr.rhodless.shared.API;
import fr.rhodless.shared.protocol.Packet;
import fr.rhodless.shared.protocol.PacketMeta;

import java.util.UUID;

/**
 * @author Hugo
 */
@PacketMeta(packetId = 2)
public abstract class CallbackPacket extends Packet {
    private final UUID callbackId;
    private final transient CallbackData callback;

    public CallbackPacket(CallbackData callback) {
        this.callback = callback;

        this.callbackId = API.getProtocolHandler().getCallback().addCallback(this);
    }

    public UUID getCallbackId() {
        return callbackId;
    }

    public CallbackData getCallback() {
        return callback;
    }
}
