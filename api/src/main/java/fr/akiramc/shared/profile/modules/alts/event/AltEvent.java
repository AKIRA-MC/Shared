package fr.akiramc.shared.profile.modules.alts.event;

import fr.akiramc.shared.event.Event;

import java.util.UUID;

public class AltEvent extends Event {
    private final UUID uniqueId;
    private final UUID altUniqueId;
    private final Result result;

    public AltEvent(UUID uniqueId, UUID altUniqueId, Result result) {
        this.uniqueId = uniqueId;
        this.altUniqueId = altUniqueId;
        this.result = result;
    }

    public UUID getUniqueId() {
        return uniqueId;
    }

    public UUID getAltUniqueId() {
        return altUniqueId;
    }

    public Result getResult() {
        return result;
    }

    public enum Result {
        ADD,
        REMOVE
    }
}
