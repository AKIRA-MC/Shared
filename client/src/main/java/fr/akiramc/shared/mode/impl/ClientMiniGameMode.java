package fr.akiramc.shared.mode.impl;

import fr.akiramc.shared.mode.ClientMode;

public class ClientMiniGameMode extends ClientMode implements MiniGameMode {
    public ClientMiniGameMode() {
    }

    public ClientMiniGameMode(String id, String name, String type) {
        super(id, name, type);
    }
}
