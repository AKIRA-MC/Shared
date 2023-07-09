package fr.rhodless.shared.protocol.callback;

import java.util.UUID;

public interface CallbackHandler {
    boolean hasCallback(UUID uuid);

    UUID addCallback(CallbackPacket callbackPacket);

    void removeCallback(UUID uuid);

    CallbackPacket getCallback(UUID uuid);
}
