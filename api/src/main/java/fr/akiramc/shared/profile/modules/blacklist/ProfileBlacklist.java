package fr.akiramc.shared.profile.modules.blacklist;

import java.util.UUID;

public interface ProfileBlacklist {

    UUID getUniqueId();

    String getReason();

    long getExecutedAt();
}
