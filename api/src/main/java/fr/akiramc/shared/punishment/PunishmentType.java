package fr.akiramc.shared.punishment;

/**
 * Represents the type of a punishment.
 */
public enum PunishmentType {
    /**
     * Warns the player. A warn typically does not have a duration and
     * is only used to notify the player that they are breaking the rules.
     */
    WARN("warn", "Warn", false, false),
    /**
     * Kicks the player from the server. A kick typically does not have a duration and
     * is only used to remove the player from the server.
     */
    KICK("kick", "Kick", true, false),
    /**
     * Mutes the player. A mute typically has a duration and is used to prevent the player
     * from sending messages in chat. The player can still read messages in chat.
     * A -1L duration means that the punishment is permanent.
     */
    MUTE("mute", "Mute", false, true),
    /**
     * Bans the player. A ban typically has a duration and is used to prevent the player
     * from joining the server. A -1L duration means that the punishment is permanent.
     * A ban can also be used to prevent the player from joining the server with a specific IP address.
     */
    BAN("ban", "Ban", true, true);

    private final String command;
    private final String name;
    private final boolean kick;
    private final boolean duration;

    /**
     * @param command  The command that is used to execute the punishment.
     * @param name     The name of the punishment.
     * @param kick     If the punishment kicks the player from the server.
     * @param duration If the punishment has a duration.
     */
    PunishmentType(String command, String name, boolean kick, boolean duration) {
        this.command = command;
        this.name = name;
        this.kick = kick;
        this.duration = duration;
    }

    /**
     * Returns the command that is used to execute the punishment.
     *
     * @return The command that is used to execute the punishment.
     */
    public String getCommand() {
        return command;
    }

    /**
     * Returns the name of the punishment.
     *
     * @return The name of the punishment.
     */
    public String getName() {
        return name;
    }

    /**
     * Returns if the punishment kicks the player from the server.
     *
     * @return If the punishment kicks the player from the server.
     */
    public boolean isKick() {
        return kick;
    }

    /**
     * Returns if the punishment has a duration.
     *
     * @return If the punishment has a duration.
     */
    public boolean isDuration() {
        return duration;
    }
}
