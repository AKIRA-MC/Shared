package fr.akiramc.shared.punishment.event;

import fr.akiramc.shared.punishment.Punishment;

public class PunishmentAddEvent extends PunishmentEvent{
    public PunishmentAddEvent(Punishment punishment) {
        super(punishment);
    }
}
