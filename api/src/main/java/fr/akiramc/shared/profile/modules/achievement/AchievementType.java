package fr.akiramc.shared.profile.modules.achievement;

public enum AchievementType {
    TEST(1, true);

    private final int goal;
    private final boolean hidden;

    AchievementType(int goal, boolean hidden) {
        this.goal = goal;
        this.hidden = hidden;
    }

    public short getId() {
        return (short) ordinal();
    }

    public int getGoal() {
        return goal;
    }

    public boolean isHidden() {
        return hidden;
    }
}
