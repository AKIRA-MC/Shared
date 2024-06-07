package fr.akiramc.shared.punishment;

import java.util.UUID;

public interface PunishmentModification {
    /**
     * @return The unique identifier of the punishment modification
     */
    UUID getId();

    /**
     * @return The unique identifier of the player that edited the punishment.
     */
    UUID getModifier();

    /**
     * @return The reason for the modification.
     */
    String getReason();

    /**
     * @return The creation time of the modification in milliseconds.
     */
    long getCreationTime();

    /**
     * @return The new duration of the punishment in milliseconds.
     */
    long getNewDuration();

    /**
     * @return The last duration of the punishment in milliseconds.
     */
    long getLastDuration();
}
