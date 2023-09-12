package fr.akiramc.shared.guild;

import java.util.UUID;

public interface GuildMember {
    UUID getUniqueId();

    String getTag();

    void setTag(String tag);

    GuildRole getRole();

    void setRole(GuildRole role);

    long getJoinTime();
}
