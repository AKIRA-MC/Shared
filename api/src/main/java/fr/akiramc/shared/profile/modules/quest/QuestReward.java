package fr.akiramc.shared.profile.modules.quest;

/**
 * Represents a reward of a quest
 */
public interface QuestReward {

    /**
     * The name of the reward
     * @return The name of the reward
     */
    String getName();

    /**
     * The description of the reward
     * @return The description of the reward
     */
    String getDescription();

    /**
     * The type of the reward
     * @return The type of the reward
     */
    QuestRewardType getRewardType();

    /**
     * The reward itself
     * @return The reward
     */
    Object getReward();
}
