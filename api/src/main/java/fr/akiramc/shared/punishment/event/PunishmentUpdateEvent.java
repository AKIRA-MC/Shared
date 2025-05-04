package fr.akiramc.shared.punishment.event;

import fr.akiramc.shared.punishment.Punishment;

public class PunishmentUpdateEvent extends PunishmentEvent {
    public PunishmentUpdateEvent(Punishment punishment) {
        super(punishment);
    }
}
