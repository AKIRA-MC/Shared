package fr.akiramc.shared.profile.modules.achievement;

import com.hazelcast.nio.serialization.DataSerializable;
import fr.akiramc.shared.API;
import fr.akiramc.shared.profile.Profile;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

@Getter
@Setter
public abstract class ClientAchievement implements Achievement {
    private final String id;
    private final String nameKey;
    private final String descriptionKey;
    private UUID firstUnlocker;

    public ClientAchievement(String id, String nameKey, String descriptionKey) {
        this.id = id;
        this.nameKey = nameKey;
        this.descriptionKey = descriptionKey;
        this.firstUnlocker = null;
    }

    @Override
    public String getName(Profile translateTo) {
        return API.getTranslationHandler().getTranslation(translateTo, nameKey);
    }

    @Override
    public List<String> getDescription(Profile translateTo) {
        return API.getTranslationHandler().getTranslations(translateTo, descriptionKey);
    }
}
