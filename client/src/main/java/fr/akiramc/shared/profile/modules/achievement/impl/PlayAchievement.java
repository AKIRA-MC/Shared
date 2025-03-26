package fr.akiramc.shared.profile.modules.achievement.impl;


import fr.akiramc.shared.profile.Profile;
import fr.akiramc.shared.profile.modules.achievement.AchievementStep;
import fr.akiramc.shared.profile.modules.achievement.ClientAchievement;
import fr.akiramc.shared.profile.modules.achievement.ClientAchievementStep;

import java.util.Set;

public class PlayAchievement extends ClientAchievement {
    public PlayAchievement() {
        super("play", "achievement_play_name", "achievement_play_description");
    }

    @Override
    public Set<AchievementStep> getSteps() {
        return Set.of(new PlayAchievementStep());
    }

    @Override
    public void reward(Profile player) {
        //TODO: Reward the player
    }

    public static class PlayAchievementStep extends ClientAchievementStep {
        public PlayAchievementStep() {
            super("play_step", "achievement_play_step_name", "achievement_play_step_description");
        }

        @Override
        public short getGoal() {
            return 1;
        }
    }
}
