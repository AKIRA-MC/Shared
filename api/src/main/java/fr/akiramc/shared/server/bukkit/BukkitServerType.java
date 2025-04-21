package fr.akiramc.shared.server.bukkit;

/**
 * Represents the type of a Bukkit server.
 */
public enum BukkitServerType {
    ALL("All"),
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
    GAMES("Games"),

    /**
     * A practice server
     */
    PRACTICE("Practice");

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

    /**
     * Get the server type from the name
     *
     * @param name The name of the server type
     * @return The server type
     */
    public static BukkitServerType fromName(String name) {
        for (BukkitServerType serverType : BukkitServerType.values()) {
            if (serverType.getName().equalsIgnoreCase(name)) {
                return serverType;
            }
        }
        return null;
    }
}
