package fr.akiramc.shared.i18n;

/**
 * Represents the languages that can be translated
 */
public enum TranslationLang {
    /**
     * French translation
     */
    FR("fr", null),
    /**
     * English translation
     */
    EN("en", FR),
    /**
     * German translation
     */
    DE("de", EN);

    private double translated = 0;

    private final String identifier;
    private final TranslationLang fallback;

    /**
     * @param identifier The identifier of the language
     */
    TranslationLang(String identifier, TranslationLang fallback) {
        this.identifier = identifier;
        this.fallback = fallback;
    }

    public static TranslationLang getFromIdentifier(String langId) {
        for (TranslationLang lang : values()) {
            if (lang.identifier().equals(langId)) {
                return lang;
            }
        }
        return null;
    }

    public void translated(double translated) {
        this.translated = translated;
    }

    public double translated() {
        return translated;
    }

    /**
     * @return The identifier of the language
     */
    public String identifier() {
        return identifier;
    }

    /**
     * @return The fallback language
     */
    public TranslationLang fallback() {
        return fallback;
    }
}
