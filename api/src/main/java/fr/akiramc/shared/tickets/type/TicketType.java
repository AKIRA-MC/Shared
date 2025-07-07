package fr.akiramc.shared.tickets.type;

public enum TicketType {
    APPEAL("appeal"),
    PLAINTE("report"),
    SUPPORT("support"),
    BAN_EVASION("evasion"),
    MOBILE_HOTSPOT("hotspot");

    private final String id;

    TicketType(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }
}