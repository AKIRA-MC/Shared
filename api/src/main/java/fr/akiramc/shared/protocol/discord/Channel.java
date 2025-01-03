package fr.akiramc.shared.protocol.discord;

/**
 * Enum for the discord channels
 */
public enum Channel {
    /**Une nouvelle sanction vient d'être ajoutée. Voici les informations sur la sanction.
     * The servers channel
     */
    SERVERS(1143596334440529981L),
    /**
     * The punishments channel
     */
    PUNISHMENTS(1143596356179591238L),
    /**
     * The logs commands channel
     */
    LOGS_COMMANDS(1304605526629285919L),

    /**
     * The logs permissions abuse channel
     */
    PERMISSIONS_ABUSE(1319823918013485237L),

    /**
     * The logs servers channel
     */
    LOGS_SERVERS(1305698014341627945L);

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
