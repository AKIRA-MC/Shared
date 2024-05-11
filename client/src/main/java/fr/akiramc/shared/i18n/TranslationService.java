package fr.akiramc.shared.i18n;

import fr.akiramc.shared.i18n.model.GetLangTranslationModel;
import fr.akiramc.shared.i18n.model.PostTranslationsModel;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;

public interface TranslationService {
    @POST("/{id}")
    Call<PostTranslationsModel> update(@Path("id") String id, @Body Translatable translatable);

    @GET("/{lang}/{id}")
    Call<GetLangTranslationModel> get(@Path("lang") String lang, @Path("id") String id);
}
