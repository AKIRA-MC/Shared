package fr.akiramc.shared.i18n.wrapper;

import lombok.AllArgsConstructor;
import lombok.Value;

@Value
@AllArgsConstructor
public class WrapperProject {
    int id;

    String name;

    String slug;
}
