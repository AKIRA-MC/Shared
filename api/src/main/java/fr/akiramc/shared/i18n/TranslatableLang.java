package fr.akiramc.shared.i18n;

public enum TranslatableLang {
    /**
     * English
     */
    EN("en"),
    /**
     * French
     */
    FR("fr");

    private final String identifier;

    /**
     * @param identifier The identifier of the language
     */
    TranslatableLang(String identifier) {
        this.identifier = identifier;
    }

    /**
     * @return The identifier of the language
     */
    public String identifier() {
        return identifier;
    }

    /**
     * Get the language from the identifier
     * The identifier is case insensitive and the result is null if the language is not found
     *
     * @param identifier The identifier of the language
     * @return The language from the identifier
     */
    public static TranslatableLang getFromIdentifier(String identifier) {
        for (TranslatableLang lang : values()) {
            if (lang.identifier().equalsIgnoreCase(identifier))
                return lang;
        }

        return null;
    }
}
