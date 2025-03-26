package fr.akiramc.shared.profile.modules.achievement;

import java.util.List;

public interface AchievementProgress {
    String getAchievementId();

    List<AchievementStepProgress> getStepsProgress();

    boolean isCompleted();

    void progressStep(String stepId, short progress);
}
