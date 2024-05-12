package fr.akiramc.shared.i18n;

import com.google.common.collect.HashBasedTable;
import com.google.common.collect.Table;
import com.google.gson.*;
import fr.akiramc.shared.i18n.model.GetLangTranslationModel;
import fr.akiramc.shared.i18n.model.PostTranslationsModel;
import fr.akiramc.shared.mongo.MongoCollection;
import fr.akiramc.shared.profile.Profile;
import fr.akiramc.shared.util.json.PostProcessAdapterFactory;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.SneakyThrows;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executors;

@SuppressWarnings("unchecked")
public class ClientTranslationHandler implements TranslationHandler {
    private static final String BACKEND_URL = "http://localhost:9669/";
    private static final Gson GSON = new GsonBuilder()
            .setPrettyPrinting()
            .registerTypeAdapterFactory(new PostProcessAdapterFactory())
            .create();
    private static final HttpClient CLIENT = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(5))
            .followRedirects(HttpClient.Redirect.ALWAYS)
            .executor(Executors.newSingleThreadExecutor())
            .build();

    private final List<Translatable> translatables = new ArrayList<>();
    private final Table<String, TranslatableLang, Translatable> translations = HashBasedTable.create();

    public ClientTranslationHandler() { }

    @Override
    @SneakyThrows
    public void registerTranslation(Translatable translatable) {
        String updated = GSON.toJson(translatable);
        System.out.println(updated);
        HttpRequest updateRequest = HttpRequest.newBuilder()
                .uri(new URI(BACKEND_URL + translatable.id()))
                .timeout(Duration.ofSeconds(5))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(updated))
                .build();

        HttpResponse<String> updateResponse = CLIENT.send(updateRequest, HttpResponse.BodyHandlers.ofString());
        if (updateResponse.statusCode() > 250) {
            throw new RuntimeException("failed to call i18n backend");
        }

        var update = GSON.fromJson(updateResponse.body(), PostTranslationsModel.class);
        if (update == null) {
            throw new RuntimeException("response body was null");
        }

        if (!update.found())
            System.out.println(update.message());

        for (TranslatableLang lang : TranslatableLang.values()) {
            if (lang == TranslatableLang.FR)
                continue;

            HttpRequest translationRequest = HttpRequest.newBuilder()
                    .uri(new URI(BACKEND_URL + lang.identifier() + "/" + translatable.id()))
                    .timeout(Duration.ofSeconds(5))
                    .GET().build();

            HttpResponse<String> translationResponse = CLIENT.send(translationRequest, HttpResponse.BodyHandlers.ofString());
            if (translationResponse.statusCode() > 250) {
                throw new RuntimeException("failed to call i18n backend: code " + translationResponse.statusCode() + " for " + translationRequest.uri());
            }

            var translation = GSON.fromJson(translationResponse.body(), GetLangTranslationModel.class);
            if (translation == null) {
                throw new RuntimeException("response body was null");
            }

            if (!translation.found()) {
                System.out.println(translation.message());
                continue;
            }

            Translatable translated = GSON.fromJson(translation.data(), translatable.getClass());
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
        return translation(clazz, profile.getLang());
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
