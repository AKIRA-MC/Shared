package fr.akiramc.shared.protocol.packets.discord;

public enum Channel {
    SERVERS(1143596334440529981L),
    PUNISHMENTS(1143596356179591238L);

    private final long id;

    Channel(long id) {
        this.id = id;
    }

    public long getId() {
        return id;
    }
}
