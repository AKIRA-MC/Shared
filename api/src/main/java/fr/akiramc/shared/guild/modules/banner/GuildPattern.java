package fr.akiramc.shared.guild.modules.banner;

public interface GuildPattern {
    /**
     * @return The pattern color
     */
    byte getDyeData();

    /**
     * @return The pattern type
     */
    String getPattern();
}
