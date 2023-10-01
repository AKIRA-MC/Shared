package fr.akiramc.shared.history;

public enum HistoryGameMode {

    JJK("Jujustu Kaisen UHC"),
    CTF("Capture The Flag"),

    ;
    private final String name;

    HistoryGameMode(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
