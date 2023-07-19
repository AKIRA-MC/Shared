package fr.rhodless.shared.guild;

import java.util.UUID;

public interface GuildMember {
    UUID getUniqueId();

    String getTag();

    void setTag(String tag);

    GuildRole getRole();

    long getJoinTime();

    void setRole(GuildRole role);
}
