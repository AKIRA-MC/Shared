package fr.akiramc.shared.achievement;

import fr.akiramc.shared.profile.modules.achievement.Achievement;
import lombok.Getter;

import java.util.HashMap;
import java.util.Map;

@Getter
public class ClientAchievementHandler implements AchievementHandler {
    private final Map<String, Achievement> achievements = new HashMap<>();

    @Override
    public Achievement getAchievement(String id) {
        return achievements.get(id);
    }

    @Override
    public void registerAchievement(Achievement achievement) {
        achievements.put(achievement.getId(), achievement);
    }
}
