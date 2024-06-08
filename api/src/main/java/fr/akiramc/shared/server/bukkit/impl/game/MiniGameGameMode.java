package fr.akiramc.shared.server.bukkit.impl.game;

/**
 * Represents the different game modes that a mini-game can have.
 */
public enum MiniGameGameMode {
    /**
     * OneShot game mode.
     */
    ONE_SHOT("One Shot", "OneShot"),
    /**
     * An unknown game mode. This value should never be used.
     */
    UNKNOWN("Unknown", "Unknown");

    private final String customName;
    private final String serviceName;

    /**
     * @param customName  The custom name of the game mode.
     * @param serviceName The service name of the game mode.
     */
    MiniGameGameMode(String customName, String serviceName) {
        this.customName = customName;
        this.serviceName = serviceName;
    }

    /**
     * Get the game mode that has the given service name.
     *
     * @param serviceName The service name of the game mode.
     * @return The game mode that has the given service name.
     */
    public static MiniGameGameMode getGameMode(String serviceName) {
        for (MiniGameGameMode gameMode : values()) {
            if (gameMode.getServiceName().equalsIgnoreCase(serviceName)) {
                return gameMode;
            }
        }

        return UNKNOWN;
    }

    /**
     * Returns the custom name of the game mode.
     *
     * @return The custom name of the game mode.
     */
    public String getCustomName() {
        return customName;
    }

    /**
     * Returns the service name of the game mode.
     *
     * @return The service name of the game mode.
     */
    public String getServiceName() {
        return serviceName;
    }
}

