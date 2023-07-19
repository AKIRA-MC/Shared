package fr.rhodless.shared.guild;

public enum GuildRole {
    LEADER("Leader"),
    OFFICER("Officier"),
    MEMBER("Membre");

    private final String name;

    GuildRole(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
