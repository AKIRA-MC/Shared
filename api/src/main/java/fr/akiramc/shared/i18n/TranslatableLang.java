package fr.akiramc.shared.i18n;

public enum TranslatableLang {
    EN("en"),
    FR("fr");

    private final String identifier;

    TranslatableLang(String identifier) {
        this.identifier = identifier;
    }

    public String getIdentifier() {
        return identifier;
    }

    public static TranslatableLang getFromIdentifier(String identifier) {
        for (TranslatableLang lang : values()) {
            if (lang.getIdentifier().equalsIgnoreCase(identifier))
                return lang;
        }

        return null;
    }
}
