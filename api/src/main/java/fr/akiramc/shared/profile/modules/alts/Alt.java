package fr.akiramc.shared.profile.modules.alts;

import java.util.UUID;

public interface Alt {
    UUID getUniqueId();

    String getMatchedIp();

    long getMatchedTime();
}
