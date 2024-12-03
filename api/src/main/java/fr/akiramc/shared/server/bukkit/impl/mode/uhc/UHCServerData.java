package fr.akiramc.shared.server.bukkit.impl.mode.uhc;

import fr.akiramc.shared.server.bukkit.impl.mode.ModeServerData;
import fr.akiramc.shared.server.bukkit.impl.mode.ModeStatus;

import java.util.Collection;
import java.util.Map;
import java.util.UUID;

/**
 * Represents the data of a UHC server
 */
public interface UHCServerData extends ModeServerData {
    /**
     * Returns the custom name of the server
     *
     * @return The custom name of the server
     */
    String getCustomName();

    /**
     * Returns if the spectators are allowed
     *
     * @return If the spectators are allowed
     */
    boolean isSpectator();

    /**
     * Returns the duration of the game
     *
     * @return The duration of the game
     */
    int getGameDuration();

    /**
     * Returns the time until the players versus player is enabled
     *
     * @return The time until the players versus player is enabled
     */
    int getTimeUntilPvP();

    /**
     * Returns the time until the border starts shrinking
     *
     * @return The time until the border starts shrinking
     */
    int getTimeUntilBorder();

    /**
     * Returns the size of the border
     *
     * @return The size of the border
     */
    int getBorderSize();

    /**
     * Returns an unmodifiable collection of scenarios (their names)
     *
     * @return An unmodifiable collection of scenarios (their names)
     */
    Collection<String> getScenarios();

    /**
     * Returns an unmodifiable collection of players that are blacklisted from the server
     *
     * @return An unmodifiable collection of players that are blacklisted from the server
     */
    Map<UUID, UHCBlacklist> getBlacklist();
}
