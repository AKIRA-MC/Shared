package fr.akiramc.shared.i18n.model;

import com.google.gson.JsonObject;
import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(fluent = true)
public class GetLangTranslationModel {
    private boolean found;
    private String message;
    private JsonObject data;
}
