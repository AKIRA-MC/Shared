package fr.rhodless.shared.rabbitmq;

import fr.rhodless.shared.rabbitmq.callback.CallbackHandler;
import fr.rhodless.shared.rabbitmq.callback.CallbackPacket;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * @author Hugo
 */
public class ClientCallbackHandler implements CallbackHandler {
    private final Map<UUID, CallbackPacket> callbacks;

    /**
     * Creates a new RabbitCallback instance.
     */
    public ClientCallbackHandler() {
        this.callbacks = new HashMap<>();
    }

    public boolean hasCallback(UUID uuid) {
        return callbacks.containsKey(uuid);
    }

    public UUID addCallback(CallbackPacket callbackPacket) {
        UUID uuid = UUID.randomUUID();
        callbacks.put(uuid, callbackPacket);

        return uuid;
    }

    public void removeCallback(UUID uuid) {
        callbacks.remove(uuid);
    }

    public CallbackPacket getCallback(UUID uuid) {
        return callbacks.get(uuid);
    }
}
