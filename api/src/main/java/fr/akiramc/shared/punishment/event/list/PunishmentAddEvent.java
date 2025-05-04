package fr.akiramc.shared.punishment.event.list;

import fr.akiramc.shared.punishment.Punishment;
import fr.akiramc.shared.punishment.event.PunishmentEvent;

public class PunishmentAddEvent extends PunishmentEvent {
    public PunishmentAddEvent(Punishment punishment) {
        super(punishment);
    }
}
