package fr.akiramc.shared.profile.modules.quest;

import java.util.List;

public interface ProfileQuest {

    /**
     * Returns the currently active quest
     *
     * @return the currently active quest
     */
    Quest getActiveQuest();

    /**
     * Sets the quest given as parameter as active for the player
     * If the quest parameter is null, the currently active quest will be unset
     *
     * @param quest The quest to set as active
     */
    void setActiveQuest(Quest quest);

    /**
     * Returns all the quests the player has access to (not including the resolved quests)
     *
     * @return all the quests the player has access to
     */
    List<Quest> getAvailableQuests();

    /**
     * Returns all the quests the player has resolved
     *
     * @return all the quests the player has resolved
     */
    List<Quest> getResolvedQuests();

    /**
     * Checks if the quest given as parameter has been resolved by the player
     *
     * @param quest The quest to check
     * @return True if the quest has been resolved, and false if not
     */
    boolean hasResolvedQuest(Quest quest);
}
