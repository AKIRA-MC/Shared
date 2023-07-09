package fr.rhodless.shared.protocol;

import fr.rhodless.shared.protocol.callback.CallbackHandler;

/*
 * This file is part of titanus.
 *
 * Copyright © 2020, Valentin ACCART <contact@v-accart.fr>. All rights reserved.
 *
 * Unauthorized using, copying, modifying and/or distributing of this file,
 * via any medium is strictly prohibited. This code is confidential.
 */
public interface ProtocolHandler {
    void registerListener(PacketListener<? extends Packet> handler);

    void registerPacket(Class<? extends Packet> packet) throws NoSuchMethodException;

    CallbackHandler getCallback();

    void sendPacket(Packet packet);
}
