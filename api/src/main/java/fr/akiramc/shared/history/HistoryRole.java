package fr.akiramc.shared.history;

public enum HistoryRole {

    PLAYER("Joueur"),
    SPECTATOR("Spectateur"),
    MODERATOR("Modérateur"),

    ;

    private final String name;

    HistoryRole(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
