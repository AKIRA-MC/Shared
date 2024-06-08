package fr.akiramc.shared.server;

/**
 * Represents the type of a global server
 */
public enum ServerType {
    /**
     * A Velocity server (Proxy)
     */
    VELOCITY("Velocity"),
    /**
     * A Bukkit server (Paper and Spigot)
     */
    BUKKIT("Bukkit");

    private final String name;

    /**
     * @param name The name of the server type
     */
    ServerType(String name) {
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
