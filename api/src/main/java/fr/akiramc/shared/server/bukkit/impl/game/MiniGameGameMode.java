package fr.akiramc.shared.server.bukkit.impl.game;

public enum MiniGameGameMode {
    ONE_SHOT("One Shot", "OneShot"),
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
     * @return The custom name of the game mode.
     */
    public String getCustomName() {
        return customName;
    }

    /**
     * @return The service name of the game mode.
     */
    public String getServiceName() {
        return serviceName;
    }
}

