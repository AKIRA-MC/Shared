package fr.rhodless.shared.server.bukkit.impl.game;

public enum MiniGameGameMode {

    GLADIATOR("Gladiator", "Gladiator"),
    UNKNOWN("Unknown", "Unknown");

    private final String customName;
    private final String serviceName;

    MiniGameGameMode(String customName, String serviceName) {
        this.customName = customName;
        this.serviceName = serviceName;
    }

    public String getCustomName() {
        return customName;
    }

    public String getServiceName() {
        return serviceName;
    }
}

