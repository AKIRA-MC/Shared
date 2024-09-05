package fr.akiramc.shared.profile.modules.quest;

public interface QuestHandler {

    /**
     * Returns a quest by its ID
     *
     * @param id The id of the quest
     * @return a quest by its ID
     */
    Quest getQuestById(String id);
}
