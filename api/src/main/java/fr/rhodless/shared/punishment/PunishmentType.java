package fr.rhodless.shared.punishment;

public enum PunishmentType {
    WARN("Warn", false, false),
    KICK("Kick", true, false),
    MUTE("Mute", false, true),
    BAN("Ban", true, true);

    private final String name;
    private final boolean kick;
    private final boolean duration;

    PunishmentType(String name, boolean kick, boolean duration) {
        this.name = name;
        this.kick = kick;
        this.duration = duration;
    }

    public String getName() {
        return name;
    }

    public boolean isKick() {
        return kick;
    }

    public boolean isDuration() {
        return duration;
    }
}
