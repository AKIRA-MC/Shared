package fr.akiramc.shared.punishment.event;

import fr.akiramc.shared.punishment.Punishment;

public class PunishmentRemoveEvent extends PunishmentEvent {
    public PunishmentRemoveEvent(Punishment punishment) {
        super(punishment);
    }
}
