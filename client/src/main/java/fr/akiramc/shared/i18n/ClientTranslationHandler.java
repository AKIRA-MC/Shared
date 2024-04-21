package fr.akiramc.shared.i18n;

import com.google.common.base.Charsets;
import com.google.common.collect.HashBasedTable;
import com.google.common.collect.Table;
import com.google.common.io.Files;
import fr.akiramc.shared.mongo.MongoCollection;
import fr.akiramc.shared.profile.Profile;
import lombok.SneakyThrows;

import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("unchecked")
public class ClientTranslationHandler implements TranslationHandler {
    private static final File TRANSLATIONS_FOLDER_NO = new File(".config/i18n");
    private static final File TRANSLATIONS_FOLDER;
    private final List<Translatable> translatables = new ArrayList<>();
    private final Table<String, TranslatableLang, Translatable> translations = HashBasedTable.create();

    static {
        if (!TRANSLATIONS_FOLDER_NO.exists()) {
            TRANSLATIONS_FOLDER_NO.mkdirs();
            TRANSLATIONS_FOLDER_NO.mkdir();
        }

        TRANSLATIONS_FOLDER = new File(TRANSLATIONS_FOLDER_NO
                .getParentFile()
                .getParentFile()
                .getParentFile()
                .getParentFile()
                .getParentFile()
                .getParentFile(),
                "i18n");

        if (!TRANSLATIONS_FOLDER.exists()) {
            TRANSLATIONS_FOLDER.mkdirs();
            TRANSLATIONS_FOLDER.mkdir();
        }
    }

    @Override
    @SneakyThrows
    public void registerTranslation(Translatable translatable) {
        String updated = MongoCollection.GSON.toJson(translatable);
        File file = new File(TRANSLATIONS_FOLDER, TranslatableLang.FR.getIdentifier() + File.separator + translatable.id() + ".json");

        if (!file.exists()) {
            file.getParentFile().mkdirs();
            file.createNewFile();
            Files.write(updated, file, Charsets.UTF_8);
        }

        for (TranslatableLang lang : TranslatableLang.values()) {
            File translatedFile = new File(TRANSLATIONS_FOLDER, lang.getIdentifier() + File.separator + translatable.id() + ".json");
            if (lang == TranslatableLang.FR)
                continue;
            if (!translatedFile.exists())
                continue;

            FileReader reader = new FileReader(translatedFile);
            Translatable translated = MongoCollection.GSON.fromJson(reader, translatable.getClass());
            reader.close();

            translations.put(translatable.id(), lang, translated);
        }
        this.translatables.add(translatable);
        this.translations.put(translatable.id(), TranslatableLang.FR, translatable);
    }

    @Override
    public <T extends Translatable> T translation(Class<T> clazz, TranslatableLang lang) {
        T translatable = null;

        for (Translatable it : translatables) {
            if (it.getClass().equals(clazz)) {
                translatable = getFromLang(it.id(), lang);
                break;
            }
        }

        return translatable;
    }

    @Override
    public <T extends Translatable> T translation(Class<T> clazz, Profile profile) {
        TranslatableLang lang = profile.getLang();
        return translation(clazz, lang);
    }

    @Override
    public <T extends Translatable> T translation(String id, TranslatableLang lang) {
        T translatable = null;

        for (Translatable it : translatables) {
            if (it.id().equals(id)) {
                translatable = getFromLang(it.id(), lang);
                break;
            }
        }

        return translatable;
    }

    private <T extends Translatable> T getFromLang(String id, TranslatableLang lang) {
        T translatable = (T) translations.get(id, lang);

        if (translatable == null)
            translatable = (T) translations.get(id, TranslatableLang.FR);

        return translatable;
    }

}
