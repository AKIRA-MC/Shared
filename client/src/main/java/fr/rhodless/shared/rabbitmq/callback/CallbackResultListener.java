package fr.rhodless.shared.rabbitmq.callback;

import fr.rhodless.shared.rabbitmq.PacketListener;
import fr.rhodless.shared.rabbitmq.ClientProtocolHandler;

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
