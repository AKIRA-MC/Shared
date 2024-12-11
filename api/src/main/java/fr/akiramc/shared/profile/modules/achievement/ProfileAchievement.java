package fr.akiramc.shared.profile.modules.achievement;

import java.util.Collection;

public interface ProfileAchievement {
    void addAchievement(Achievement achievement);

    void removeAchievement(Achievement achievement);

    Achievement createAchievement(AchievementType achievementType);

    Achievement createAchievement(short id, int goal);

    Achievement getAchievement(AchievementType achievementType);

    Achievement getAchievement(short id);

    Collection<Achievement> getAchievements();
}
