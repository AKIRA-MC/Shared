package fr.akiramc.shared.profile.modules.achievement;

import java.util.Map;
import java.util.UUID;

public interface ProfileAchievement {
    Map<String, AchievementProgress> getAchievements();
    void progressAchievement(String achievementId, String stepId, short progress);
}
