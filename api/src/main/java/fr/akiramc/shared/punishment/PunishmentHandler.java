package fr.akiramc.shared.punishment;

import java.util.Collection;
import java.util.UUID;

public interface PunishmentHandler {
    Collection<Punishment> getPunishments(UUID uuid);

    Collection<Punishment> getAllPunishments(UUID uuid);

    void addPunishment(Punishment punishment);

    void removePunishment(Punishment punishment);

    void updatePunishment(Punishment punishment);

    Punishment getActivePunishment(UUID uuid, PunishmentType type);

    Punishment getActivePunishmentWithAlts(UUID uuid, PunishmentType type);

    Punishment createPunishment(PunishmentType type, UUID player, UUID executor, String reason);

    Punishment createPunishment(PunishmentType type, UUID player, UUID executor, String reason, long duration);
}
