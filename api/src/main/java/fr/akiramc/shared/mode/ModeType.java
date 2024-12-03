package fr.akiramc.shared.mode;

import fr.akiramc.shared.server.bukkit.impl.mode.ModeServerData;

public interface ModeType {
    String getName();

    Class<? extends ModeServerData> getServerDataClass();
}
