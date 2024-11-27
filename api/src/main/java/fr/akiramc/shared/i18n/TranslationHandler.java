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
}
