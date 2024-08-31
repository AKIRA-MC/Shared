package fr.akiramc.shared.profile.modules.quest;

/**
 * Represents a quest
 */
public interface Quest {

    /**
     * Returns the name of the quest
     *
     * @return The name of the quest
     */
    String getName();

    /**
     * Returns the id of the quest based on its name
     *
     * @return The id of the quest
     */
    default String getId() {
        return getName().toLowerCase().replace(" ", "_").replace("/", "");
    }

    /**
     * Returns the description of the quest
     *
     * @return The description of the quest
     */
    String getDescription();

    /**
     * Returns the type of the reward
     *
     * @return The type of the reward
     */
    QuestRewardType getRewardType();
}
