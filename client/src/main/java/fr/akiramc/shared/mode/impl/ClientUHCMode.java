package fr.akiramc.shared.mode.impl;

import fr.akiramc.shared.mode.ClientMode;
import fr.akiramc.shared.mode.npc.ClientModeNPC;
import fr.akiramc.shared.mode.price.ClientModePrice;
import fr.akiramc.shared.mode.statistics.ClientModeStatistics;

import java.util.Set;
import java.util.UUID;

public class ClientUHCMode extends ClientMode implements UHCMode {
    public ClientUHCMode() {
    }

    public ClientUHCMode(String id, String name, String type) {
        super(id, name, type);
    }
}
