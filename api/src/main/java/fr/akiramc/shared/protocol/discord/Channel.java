package fr.akiramc.shared.protocol.discord;

/**
 * Enum for the discord channels
 */
public enum Channel {
    /**
     * The servers channel
     */
    SERVERS(1143596334440529981L),
    /**
     * The punishments channel
     */
    PUNISHMENTS(1143596356179591238L);

    private final long id;

    /**
     * @param id The id of the channel
     */
    Channel(long id) {
        this.id = id;
    }

    /**
     * Returns the id of the channel
     *
     * @return The id of the channel
     */
    public long getId() {
        return id;
    }
}
