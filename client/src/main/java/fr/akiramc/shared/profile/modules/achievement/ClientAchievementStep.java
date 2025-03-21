package fr.akiramc.shared.profile.modules.achievement;

import com.hazelcast.nio.serialization.DataSerializable;
import fr.akiramc.shared.API;
import fr.akiramc.shared.profile.Profile;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public abstract class ClientAchievementStep implements AchievementStep {
    private final String id;
    private final String nameKey;
    private final String descriptionKey;

    public ClientAchievementStep(String id, String nameKey, String descriptionKey) {
        this.id = id;
        this.nameKey = nameKey;
        this.descriptionKey = descriptionKey;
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
