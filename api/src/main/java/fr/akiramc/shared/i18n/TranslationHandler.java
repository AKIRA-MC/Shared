package fr.akiramc.shared.i18n;

import fr.akiramc.shared.API;
import fr.akiramc.shared.profile.Profile;

/**
 * This interface is used to manage the translation of the plugin.
 *
 * @see API#getTranslationHandler()
 */
public interface TranslationHandler {
    /**
     * Registers a translatable
     *
     * @param translatable The translatable to register
     */
    void registerTranslation(Translatable translatable);

    /**
     * Translates a translatable for a profile
     *
     * @param clazz   The class of the translatable
     * @param profile The profile to translate for
     * @param <T>     The type of the translatable
     * @return The translated translatable
     * @see API#translation(Class, Profile)
     */
    <T extends Translatable> T translation(Class<T> clazz, Profile profile);

    /**
     * Translates a translatable for a language
     *
     * @param clazz The class of the translatable
     * @param lang  The language to translate to
     * @param <T>   The type of the translatable
     * @return The translated translatable
     * @see API#translation(Class, TranslatableLang)
     */
    <T extends Translatable> T translation(Class<T> clazz, TranslatableLang lang);

    /**
     * Gets a translatable by its id and its language
     *
     * @param id   The id of the translatable
     * @param lang The language to translate to
     * @param <T>  The type of the translatable
     * @return The translated translatable
     */
    <T extends Translatable> T translation(String id, TranslatableLang lang);
}
