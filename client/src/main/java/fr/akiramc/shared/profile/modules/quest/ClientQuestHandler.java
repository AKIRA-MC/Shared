package fr.akiramc.shared.profile.modules.quest;

import fr.akiramc.shared.ClientAPI;
import fr.akiramc.shared.profile.modules.quest.impl.ExempleQuest;

import java.util.HashMap;
import java.util.Map;

public class ClientQuestHandler implements QuestHandler {

    private final ClientAPI clientAPI;

    private final Map<Class<? extends Quest>, Quest> registeredQuests;

    public ClientQuestHandler(ClientAPI clientAPI) {
        this.clientAPI = clientAPI;

        registeredQuests = new HashMap<>();
        registerQuests();
    }

    @Override
    public Quest getQuestById(String id) {
        for (Quest quest : registeredQuests.values()) {
            if (quest.getId().equals(id)) {
                return quest;
            }
        }
        return null;
    }

    private void registerQuests() {
        registerQuest(new ExempleQuest());
    }

    private void registerQuest(Quest quest) {
        registeredQuests.put(quest.getClass(), quest);
    }
}
