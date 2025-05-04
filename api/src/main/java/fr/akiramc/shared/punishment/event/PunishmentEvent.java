package fr.akiramc.shared.punishment.event;

import fr.akiramc.shared.event.Event;
import fr.akiramc.shared.punishment.Punishment;

public abstract class PunishmentEvent extends Event {
    private final Punishment punishment;

    protected PunishmentEvent(Punishment punishment) {
        this.punishment = punishment;
    }

    public Punishment getPunishment() {
        return punishment;
    }
}
