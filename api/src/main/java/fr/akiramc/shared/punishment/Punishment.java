package fr.akiramc.shared.punishment;

import java.util.List;
import java.util.UUID;

public interface Punishment {
    /**
     * @return The unique identifier of the punishment.
     */
    UUID getId();

    /**
     * @return The type of punishment.
     */
    PunishmentType getType();

    /**
     * @return The unique identifier of the player that is being punished.
     */
    UUID getPlayer();

    /**
     * @return The unique identifier of the player that executed the punishment.
     */
    UUID getExecutor();

    /**
     * @return The reason for the punishment.
     */
    String getReason();

    /**
     * @return The duration of the punishment in milliseconds.
     */
    long getDuration();

    /**
     * @param duration The duration of the punishment in milliseconds.
     */
    void setDuration(long duration);

    /**
     * @return The creation time of the punishment in milliseconds.
     */
    long getCreationTime();

    /**
     * @return The expiration date of the punishment in milliseconds.
     */
    long getExpirationDate();

    /**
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
     * @param punishmentModification The modification to add.
     */
    void addModification(PunishmentModification punishmentModification);

    /**
     * @param modificationId The unique identifier of the modification to remove.
     */
    void removeModification(UUID modificationId);
}
