package fr.akiramc.shared.server.bukkit;

/**
 * Represents the type of a Bukkit server.
 */
public enum BukkitServerType {
    /**
     * A typical lobby server
     */
    LOBBY("Lobby"),
    /**
     * A UHC server
     */
    UHC("UHC"),
    /**
     * A mini-game server
     */
    GAMES("Games");

    private final String name;

    /**
     * @param name The name of the server type
     */
    BukkitServerType(String name) {
        this.name = name;
    }

    /**
     * Get the name of the server type
     *
     * @return The name of the server type
     */
    public String getName() {
        return name;
    }
}
