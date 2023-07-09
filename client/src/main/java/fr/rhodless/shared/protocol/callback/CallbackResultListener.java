package fr.rhodless.shared.protocol.callback;

import fr.rhodless.shared.protocol.PacketListener;
import fr.rhodless.shared.protocol.ClientProtocolHandler;

import java.util.UUID;

/**
 * @author Hugo
 */
public class CallbackResultListener extends PacketListener<CallbackResultPacket> {
    public CallbackResultListener() {
        super(CallbackResultPacket.class);
    }

    @Override
    public void onReceive(CallbackResultPacket packet) {
        UUID packetId = packet.getCallbackId();

        if (!ClientProtocolHandler.getInstance().getCallback().hasCallback(packetId)) return;

        CallbackPacket callbackPacket = ClientProtocolHandler.getInstance().getCallback().getCallback(packetId);
        callbackPacket.getCallback().onCallback(packet.getData());

        ClientProtocolHandler.getInstance().getCallback().removeCallback(packetId);
    }
}
