package fr.akiramc.shared.punishment;

import java.util.UUID;

/**
 * Represents a punishment modification.
 */
public interface PunishmentModification {
    /**
     * Returns the unique identifier of the punishment modification.
     *
     * @return The unique identifier of the punishment modification
     */
    UUID getId();

    /**
     * Returns the unique identifier of the punishment that was modified.
     *
     * @return The unique identifier of the player that edited the punishment.
     */
    UUID getModifier();

    /**
     * Returns the reason for the modification.
     *
     * @return The reason for the modification.
     */
    String getReason();

    /**
     * Returns the creation time of the modification in milliseconds.
     *
     * @return The creation time of the modification in milliseconds.
     */
    long getCreationTime();

    /**
     * Returns the new reason for the punishment.
     *
     * @return The new duration of the punishment in milliseconds.
     */
    long getNewDuration();

    /**
     * @return The last duration of the punishment in milliseconds.
     */
    long getLastDuration();
}
