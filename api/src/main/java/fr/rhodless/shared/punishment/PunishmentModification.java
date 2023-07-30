package fr.rhodless.shared.punishment;

import java.util.UUID;

public interface PunishmentModification {
    UUID getId();

    UUID getModifier();

    String getReason();

    long getCreationTime();

    long getNewDuration();

    long getLastDuration();
}
