package fr.akiramc.shared.punishment;

import fr.akiramc.shared.API;
import fr.akiramc.shared.server.bukkit.BukkitServerType;

import java.util.Collection;
import java.util.List;
import java.util.UUID;

/**
 * The punishment handler is used to manage the punishments of the players.
 *
 * @see API#getPunishmentHandler()
 */
public interface PunishmentHandler {
    /**
     * Get all punishments for a player synchronously.
     * This method blocks the calling thread until the data is available.
     * <p>
     * This method retrieves the punishments of the player without their alts.
     * <p>
     * The method returns an unmodifiable collection, to edit the collection
     * use {@link #addPunishment(Punishment)} and {@link #removePunishment(Punishment)}.
     *
     * @param uuid The UUID of the player
     * @return A collection of all punishments for the player
     * @see #getAllPunishments(UUID) To get the punishments of the player and their alts
     */
    Collection<Punishment> getPunishments(UUID uuid);

    /**
     * Get all punishments for a player and their alts synchronously.
     * This method blocks the calling thread until the data is available.
     * <p>
     * The method returns an unmodifiable collection, to edit the collection
     * use {@link #addPunishment(Punishment)} and {@link #removePunishment(Punishment)}.
     *
     * @param uuid The UUID of the player
     * @return A collection of all punishments for the player and their alts
     */
    Collection<Punishment> getAllPunishments(UUID uuid);

    /**
     * Add a punishment to the punishment handler.
     *
     * @param punishment The punishment to add
     */
    void addPunishment(Punishment punishment);

    /**
     * Remove a punishment from the punishment handler.
     *
     * @param punishment The punishment to remove
     */
    void removePunishment(Punishment punishment);

    /**
     * Update a punishment in the punishment handler.
     *
     * @param punishment The punishment to update
     */
    void updatePunishment(Punishment punishment);

    /**
     * This method returns the active punishment of the player.
     * A player cannot have multiple active punishments of the same type.
     * <p>
     * The method is used synchronously, this means that the calling thread will block
     * until the data is available.
     *
     * @param uuid The UUID of the player
     * @param type The type of punishment
     * @return The active punishment of the player
     */

    Punishment getActivePunishment(UUID uuid, PunishmentType type);

    List<Punishment> getActivePunishments(UUID uuid);

    List<Punishment> getActivePunishments(UUID uuid, PunishmentType type);
    /**
     * This method returns the active punishment of the player and their alts.
     * A player cannot have multiple active punishments of the same type.
     * <p>
     * The method is used synchronously, this means that the calling thread will block
     *
     * @param uuid The UUID of the player
     * @param type The type of punishment
     * @return The active punishment of the player and their alts
     */
    Punishment getActivePunishmentWithAlts(UUID uuid, PunishmentType type);

    List<Punishment> getActivePunishmentsWithAlts(UUID uuid, PunishmentType type);

    List<Punishment> getActivePunishmentsWithAlts(UUID uuid);

    /**
     * Create a punishment for a player without a duration.
     *
     * @param type     The type of punishment
     * @param player   The UUID of the player
     * @param executor The UUID of the executor
     * @param reason   The reason for the punishment
     * @return The created punishment
     */
    Punishment createPunishment(PunishmentType type, BukkitServerType serverType, UUID player, UUID executor, String reason);

    /**
     * Create a punishment for a player.
     *
     * @param type     The type of punishment
     * @param player   The UUID of the player
     * @param executor The UUID of the executor
     * @param reason   The reason for the punishment
     * @param duration The duration of the punishment in milliseconds
     * @return The created punishment
     */
    Punishment createPunishment(PunishmentType type, BukkitServerType serverType, UUID player, UUID executor, String reason, long duration);

    boolean isScreenShare(UUID uniqueId);

    void addScreenShare(UUID uniqueId);

    void removeScreenShare(UUID uniqueId);

    List<UUID> getScreenShare();
}
