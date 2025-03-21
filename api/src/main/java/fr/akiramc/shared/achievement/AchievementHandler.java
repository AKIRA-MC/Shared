package fr.akiramc.shared.achievement;

import fr.akiramc.shared.profile.modules.achievement.Achievement;

import java.util.Map;

public interface AchievementHandler {
    Map<String, Achievement> getAchievements();

    Achievement getAchievement(String id);

    void registerAchievement(Achievement achievement);
}
