package fr.akiramc.shared.guild.modules.banner;

/**
 * This class represents a guild pattern. A guild pattern is a pattern that is displayed in the guild member list.
 */
public interface GuildPattern {
    /**
     * The pattern color is the color of the pattern
     *
     * @return The pattern color
     */
    byte getDyeData();

    /**
     * The pattern type is the type of the pattern
     *
     * @return The pattern type
     */
    String getPattern();
}
