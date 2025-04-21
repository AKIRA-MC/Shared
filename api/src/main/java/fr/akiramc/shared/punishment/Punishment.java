package fr.akiramc.shared.punishment;

import fr.akiramc.shared.server.bukkit.BukkitServerType;

import java.util.List;
import java.util.UUID;

/**
 * Represents a punishment that can be applied to a player.
 */
public interface Punishment {
    /**
     * Returns the unique identifier of the punishment.
     *
     * @return The unique identifier of the punishment.
     */
    UUID getId();

    /**
     * Returns the type of punishment.
     *
     * @return The type of punishment.
     */
    PunishmentType getType();

    /**
     * Returns the server type where the punishment was applied.
     *
     * @return The server type where the punishment was applied.
     */
    BukkitServerType getServerType();

    /**
     * Returns the unique identifier of the player that is being punished.
     *
     * @return The unique identifier of the player that is being punished.
     */
    UUID getPlayer();

    /**
     * Returns the unique identifier of the player that executed the punishment.
     *
     * @return The unique identifier of the player that executed the punishment.
     */
    UUID getExecutor();

    /**
     * Returns the reason for the punishment.
     *
     * @return The reason for the punishment.
     */
    String getReason();

    /**
     * Returns the duration of the punishment in milliseconds.
     *
     * @return The duration of the punishment in milliseconds.
     */
    long getDuration();

    /**
     * Returns the duration of the punishment in milliseconds.
     *
     * @param duration The duration of the punishment in milliseconds.
     */
    void setDuration(long duration);

    /**
     * Returns the creation time of the punishment in milliseconds.
     *
     * @return The creation time of the punishment in milliseconds.
     */
    long getCreationTime();

    /**
     * Returns the expiration date of the punishment in milliseconds.
     *
     * @return The expiration date of the punishment in milliseconds.
     */
    long getExpirationDate();

    void setValid(boolean valid);

    boolean isInvalid();

    /**
     * Returns if the punishment is valid.
     *
     * @return If the punishment is valid.
     */
    boolean isValid();

    /**
     * This method returns an unmodifiable list of the modifications.
     * Use {@link #addModification(PunishmentModification)} to add a modification.
     * and {@link #removeModification(UUID)} to remove a modification.
     *
     * @return The modifications of the punishment.
     */
    List<PunishmentModification> getModifications();

    /**
     * Returns the punishment modification with the specified unique identifier.
     *
     * @param punishmentModification The modification to add.
     */
    void addModification(PunishmentModification punishmentModification);

    /**
     * Removes the punishment modification with the specified unique identifier.
     *
     * @param modificationId The unique identifier of the modification to remove.
     */
    void removeModification(UUID modificationId);
}
