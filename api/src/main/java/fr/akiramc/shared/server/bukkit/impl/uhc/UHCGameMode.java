package fr.akiramc.shared.server.bukkit.impl.uhc;

public enum UHCGameMode {
    JJK("JJK UHC", "Jujutsu Kaisen", "JJK"),
    FT("FT UHC", "Fairy Tail", "FT"),
    LG("LG UHC", "Loup Garou", "LG");

    private final String quickName;
    private final String customName;
    private final String serviceName;

    UHCGameMode(String quickName, String customName, String serviceName) {
        this.quickName = quickName;
        this.customName = customName;
        this.serviceName = serviceName;
    }

    public String getQuickName() {
        return quickName;
    }

    public String getCustomName() {
        return customName;
    }

    public String getServiceName() {
        return serviceName;
    }
}
