package fr.akiramc.shared.punishment;

public enum PunishmentType {
    WARN("warn", "Warn", false, false),
    KICK("kick", "Kick", true, false),
    MUTE("mute", "Mute", false, true),
    BAN("ban", "Ban", true, true);

    private final String command;
    private final String name;
    private final boolean kick;
    private final boolean duration;

    PunishmentType(String command, String name, boolean kick, boolean duration) {
        this.command = command;
        this.name = name;
        this.kick = kick;
        this.duration = duration;
    }

    public String getCommand() {
        return command;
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
