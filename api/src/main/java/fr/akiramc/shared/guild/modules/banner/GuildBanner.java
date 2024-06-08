package fr.akiramc.shared.guild.modules.banner;

import java.util.Collection;

/**
 * This class represents a guild banner. A guild banner is a banner that is displayed in the guild member list.
 */
public interface GuildBanner {
    /**
     * Returns the base color of the banner
     *
     * @return The base color of the banner
     */
    byte getDyeColor();

    /**
     * Sets the base color of the banner
     *
     * @param dyeColor The base color of the banner
     */
    void setDyeColor(byte dyeColor);

    /**
     * Returns the patterns of the banner
     *
     * @return The patterns of the banner
     */
    Collection<GuildPattern> getPatterns();

    /**
     * Sets the patterns of the banner
     *
     * @param patterns The patterns of the banner
     */
    void setPatterns(Collection<GuildPattern> patterns);

    /**
     * Adds a pattern to the banner
     *
     * @param pattern The pattern to add
     */
    void addPattern(GuildPattern pattern);

    /**
     * Removes a pattern from the banner
     *
     * @param pattern The pattern to remove
     */
    void removePattern(GuildPattern pattern);
}
