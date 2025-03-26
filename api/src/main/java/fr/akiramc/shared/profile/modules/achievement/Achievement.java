package fr.akiramc.shared.profile.modules.achievement;

import fr.akiramc.shared.profile.Profile;

import java.util.List;
import java.util.Set;
import java.util.UUID;

public interface Achievement {
    String getId();

    String getName(Profile translateTo);

    List<String> getDescription(Profile translateTo);

    Set<AchievementStep> getSteps();

    UUID getFirstUnlocker();

    void setFirstUnlocker(UUID firstUnlocker);

    void reward(Profile player);
}
