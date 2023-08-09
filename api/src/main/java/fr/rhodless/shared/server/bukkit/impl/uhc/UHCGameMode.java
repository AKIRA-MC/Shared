package fr.rhodless.shared.server.bukkit.impl.uhc;

public enum UHCGameMode {
    JJK("Jujutsu Kaisen UHC", "JJK");

    private final String customName;
    private final String serviceName;

    UHCGameMode(String customName, String serviceName) {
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
