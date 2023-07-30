package fr.rhodless.shared.punishment;

import java.util.Collection;
import java.util.List;
import java.util.UUID;

public interface Punishment {
    UUID getId();

    PunishmentType getType();

    UUID getPlayer();

    UUID getExecutor();

    String getReason();

    long getDuration();

    void setDuration(long duration);

    long getCreationTime();

    long getExpirationDate();

    boolean isValid();

    List<PunishmentModification> getModifications();

    void addModification(PunishmentModification punishmentModification);

    void removeModification(UUID modificationId);
}
