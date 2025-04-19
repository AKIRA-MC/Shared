package fr.akiramc.shared.i18n;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import fr.akiramc.shared.ClientAPI;
import fr.akiramc.shared.i18n.wrapper.WrapperProject;
import fr.akiramc.shared.profile.Profile;
import fr.akiramc.shared.util.json.PostProcessAdapterFactory;
import okhttp3.OkHttpClient;
import okhttp3.Request;

import java.time.Duration;
import java.util.*;

public class ClientTranslationHandler implements TranslationHandler {
    private static final Gson GSON = new GsonBuilder()
            .setPrettyPrinting()
            .registerTypeAdapterFactory(new PostProcessAdapterFactory())
            .create();
    public static final String TRANSLATION_URL = "http://" + System.getenv("TOLGEE_IP") + ":8085/v2/projects";
    public static final String MISSING_TRANSLATION = "{Missing translation for key '%s'}";
    public static final TranslationLang DEFAULT_LANGUAGE = TranslationLang.FR;

    private final ClientAPI clientAPI;
    private final OkHttpClient httpclient;

    private final String apiKey;

    private final List<WrapperProject> projects = new ArrayList<>();
    private Map<TranslationLang, Map<String, String>> translations = new HashMap<>();

    public ClientTranslationHandler(ClientAPI clientAPI) {
        this.clientAPI = clientAPI;

        this.httpclient = new OkHttpClient.Builder()
                .connectTimeout(Duration.ofSeconds(5))
                .readTimeout(Duration.ofSeconds(5))
                .build();
        this.apiKey = System.getenv("TRANSLATION_API_KEY");

        try {
            refreshTranslations();
        } catch (Exception ignored) {
        }
    }

    private void loadTranslations() {
        String languages = String.join(",", Arrays.stream(TranslationLang.values()).map(TranslationLang::identifier).toList());
        for (WrapperProject project : projects) {
            Request.Builder request = new Request.Builder()
                    .url(TRANSLATION_URL + "/" + project.getId() + "/translations/" + languages)
                    .addHeader("User-Agent", "AKIRA - Translations")
                    .addHeader("X-API-Key", apiKey);

            try (okhttp3.Response response = httpclient.newCall(request.build()).execute()) {
                if (!response.isSuccessful() || response.body() == null) {
                    clientAPI.getLogger().severe("Failed to load translations for project " + project.getName() + ": " + response.code());
                    continue;
                }

                // ex: {
                //    "fr": {
                //        "party_create": "Vous venez de créer une §aparty§f.\ntest"
                //    },
                //    "en": {
                //        "party_create": "test"
                //    },
                //    "de": {
                //        "party_create": "test3"
                //    }
                //}
                JsonObject object = GSON.fromJson(response.body().string(), JsonObject.class);
                for (TranslationLang lang : TranslationLang.values()) {
                    JsonObject langObject = object.getAsJsonObject(lang.identifier());
                    Map<String, String> translations = this.translations.computeIfAbsent(lang, k -> new HashMap<>());

                    for (Map.Entry<String, JsonElement> entry : langObject.entrySet()) {
                        translations.put(entry.getKey(), entry.getValue().getAsString());
                    }
                }

            } catch (Exception e) {
                clientAPI.getLogger().severe("Failed to load translations for project " + project.getName() + ": " + e.getMessage());
            }
        }
    }

    private void loadProjects() {
        Request.Builder request = new Request.Builder()
                .url(TRANSLATION_URL)
                .addHeader("User-Agent", "AKIRA - Translations")
                .addHeader("X-API-Key", apiKey);

        try (okhttp3.Response response = httpclient.newCall(request.build()).execute()) {
            if (!response.isSuccessful() || response.body() == null) {
                clientAPI.getLogger().severe("Failed to load projects: " + response.code());
                return;
            }

            JsonObject object = GSON.fromJson(response.body().string(), JsonObject.class);
            JsonElement element = object.get("_embedded").getAsJsonObject().get("projects");

            WrapperProject[] projects = GSON.fromJson(element, WrapperProject[].class);
            this.projects.addAll(Arrays.asList(projects));
            clientAPI.getLogger().info("Loaded " + projects.length + " projects");
        } catch (Exception e) {
            clientAPI.getLogger().severe("Failed to load projects: " + e.getMessage());
        }
    }

    @Override
    public void refreshTranslations() {
        this.projects.clear();
        this.translations.clear();

        this.loadProjects();
        this.loadTranslations();

        int defaultSize = this.translations.get(DEFAULT_LANGUAGE).size();
        for (TranslationLang lang : TranslationLang.values()) {
            int size = this.translations.get(lang).size();
            lang.translated((double) size / defaultSize);
        }

        Map<TranslationLang, Map<String, String>> optimizedTranslations = new HashMap<>(TranslationLang.values().length);

        for (Map.Entry<TranslationLang, Map<String, String>> langEntry : this.translations.entrySet()) {
            Map<String, String> langTranslations = langEntry.getValue();
            Map<String, String> optimizedLangMap = new HashMap<>(langTranslations.size());

            for (Map.Entry<String, String> entry : langTranslations.entrySet()) {
                String internedKey = entry.getKey().intern();
                optimizedLangMap.put(internedKey, entry.getValue());
            }

            optimizedTranslations.put(langEntry.getKey(), Map.copyOf(optimizedLangMap));
        }

        this.translations = Map.copyOf(optimizedTranslations);
        System.gc();
    }

    @Override
    public String getTranslation(Profile profile, String key, String... placeholders) {
        TranslationLang lang = profile.getLang();
        String result = getTranslation(lang, key);
        if (result == null) {
            result = String.format(MISSING_TRANSLATION, key);
        }

        for (int i = 0; i < placeholders.length; i++) {
            result = result.replace("{" + i + "}", placeholders[i]);
        }

        return result;
    }

    public String getTranslation(TranslationLang lang, String key) {
        String result = null;
        TranslationLang toTest = lang;
        while (result == null) {
            if (toTest == null) {
                return null;
            }

            Map<String, String> translations = this.translations.get(toTest);
            result = translations.get(key);

            toTest = toTest.fallback();
        }

        return result;
    }

    @Override
    public List<String> getTranslations(Profile profile, String key, String... placeholders) {
        String result = getTranslation(profile, key, placeholders);
        return new ArrayList<>(List.of(result.split("\n")));
    }
}
