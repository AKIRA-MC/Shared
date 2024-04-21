package fr.akiramc.shared.i18n;

import fr.akiramc.shared.profile.Profile;

public interface TranslationHandler {
    void registerTranslation(Translatable translatable);

    <T extends Translatable> T translation(Class<T> clazz, Profile profile);

    <T extends Translatable> T translation(Class<T> clazz, TranslatableLang lang);

    <T extends Translatable> T translation(String id, TranslatableLang lang);
}
