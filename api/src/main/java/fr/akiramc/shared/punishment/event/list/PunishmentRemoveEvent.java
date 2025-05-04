package fr.akiramc.shared.punishment.event.list;

import fr.akiramc.shared.punishment.Punishment;
import fr.akiramc.shared.punishment.event.PunishmentEvent;

public class PunishmentRemoveEvent extends PunishmentEvent {
    public PunishmentRemoveEvent(Punishment punishment) {
        super(punishment);
    }
}
