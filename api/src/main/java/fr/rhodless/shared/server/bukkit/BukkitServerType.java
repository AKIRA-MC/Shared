package fr.rhodless.shared.server.bukkit;

public enum BukkitServerType {
    LOBBY("Lobby"),
    UHC("UHC"),
    GAMES("Games");

    private final String name;

    BukkitServerType(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
