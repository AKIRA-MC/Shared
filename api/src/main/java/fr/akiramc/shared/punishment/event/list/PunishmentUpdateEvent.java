package fr.akiramc.shared.punishment.event.list;

import fr.akiramc.shared.punishment.Punishment;
import fr.akiramc.shared.punishment.event.PunishmentEvent;

public class PunishmentUpdateEvent extends PunishmentEvent {
    public PunishmentUpdateEvent(Punishment punishment) {
        super(punishment);
    }
}
