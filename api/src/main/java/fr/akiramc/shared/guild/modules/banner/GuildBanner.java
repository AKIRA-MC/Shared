package fr.akiramc.shared.guild.modules.banner;

import java.util.Collection;

public interface GuildBanner {
    byte getDyeColor();

    void setDyeColor(byte dyeColor);

    Collection<GuildPattern> getPatterns();

    void setPatterns(Collection<GuildPattern> patterns);

    void addPattern(GuildPattern pattern);

    void removePattern(GuildPattern pattern);

    GuildBanner clone();

    boolean equals(Object o);
}
