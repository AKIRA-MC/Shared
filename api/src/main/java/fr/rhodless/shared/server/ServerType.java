package fr.rhodless.shared.server;

public enum ServerType {
    VELOCITY("Velocity"),
    BUKKIT("Bukkit");

    private final String name;

    ServerType(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
