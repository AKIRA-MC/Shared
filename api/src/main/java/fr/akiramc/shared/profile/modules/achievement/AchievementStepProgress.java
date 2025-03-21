package fr.akiramc.shared.profile.modules.achievement;

public interface AchievementStepProgress {
    String getStepId();

    short getProgress();
    short getGoal();

    boolean isCompleted();
}
