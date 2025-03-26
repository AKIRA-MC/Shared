package fr.akiramc.shared.profile.modules.achievement;

import fr.akiramc.shared.profile.Profile;

import java.util.List;

public interface AchievementStep {
    String getId();

    String getName(Profile translateTo);

    List<String> getDescription(Profile translateTo);

    short getGoal();
}
