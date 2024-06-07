package fr.akiramc.shared.guild.modules.banner;

import java.util.Collection;

public interface GuildBanner {
    /**
     * @return The base color of the banner
     */
    byte getDyeColor();

    /**
     * @param dyeColor The base color of the banner
     */
    void setDyeColor(byte dyeColor);

    /**
     * @return The patterns of the banner
     */
    Collection<GuildPattern> getPatterns();

    /**
     * @param patterns The patterns of the banner
     */
    void setPatterns(Collection<GuildPattern> patterns);

    /**
     * @param pattern The pattern to add
     */
    void addPattern(GuildPattern pattern);

    /**
     * @param pattern The pattern to remove
     */
    void removePattern(GuildPattern pattern);

    GuildBanner clone();

    boolean equals(Object o);
}
