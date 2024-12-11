package fr.akiramc.shared.profile.modules.achievement;

public interface Achievement {
    short getId();

    int getProgress();

    void setProgress(int progress);

    int getGoal();

    boolean isCompleted();
}
