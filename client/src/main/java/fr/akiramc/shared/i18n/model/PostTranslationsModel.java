package fr.akiramc.shared.i18n.model;

import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(fluent = true)
public class PostTranslationsModel {
    private boolean found;
    private String message;
}
