package fr.akiramc.shared.profile.modules.quest;

import java.util.List;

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
     * Returns the objectives of the quest
     *
     * @return the objectives of the quest
     */
    List<QuestObjective> getObjectives();

    /**
     * Returns the reward on quest complete
     *
     * @return The reward
     */
    QuestReward getReward();

    /**
     * Returns the required quests to access this one
     *
     * @return A list of the required quests
     */
    List<Quest> getRequiredQuests();

    /**
     * Check if the quest given as parameter is required or not
     *
     * @param quest The quest to check if required
     * @return True if the given
     */
    default boolean isRequired(Quest quest) {
        for (Quest q : getRequiredQuests()) {
            if (q.getId().equals(quest.getId())) {
                return true;
            }
        }
        return false;
    }
}
