package fr.akiramc.shared.i18n;

import fr.akiramc.shared.API;
import fr.akiramc.shared.profile.Profile;

import java.util.List;

/**
 * This interface is used to manage the translation of the plugin.
 *
 * @see API#getTranslationHandler()
 */
public interface TranslationHandler {
    void refreshTranslations();

    String getTranslation(Profile profile, String key, String... placeholders);

    List<String> getTranslations(Profile profile, String key, String... placeholders);
    
    /**
     * Gets a translation for the given key and creates it in Tolgee if it doesn't exist.
     *
     * @param profile The profile to get the translation for
     * @param key The translation key
     * @param defaultValue The default value to use if the key doesn't exist
     * @param placeholders The placeholders to replace in the translation
     * @return The translated string
     */
    String getOrCreateTranslation(Profile profile, String key, String defaultValue, String... placeholders);
    
    /**
     * Gets translations as a list of strings for the given key and creates it in Tolgee if it doesn't exist.
     *
     * @param profile The profile to get the translation for
     * @param key The translation key
     * @param defaultValue The default value to use if the key doesn't exist
     * @param placeholders The placeholders to replace in the translation
     * @return The list of translated strings (split by newline)
     */
    List<String> getOrCreateTranslations(Profile profile, String key, String defaultValue, String... placeholders);
}
