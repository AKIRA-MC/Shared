package fr.akiramc.shared.profile.modules.quest.impl;

import fr.akiramc.shared.profile.modules.quest.Quest;
import fr.akiramc.shared.profile.modules.quest.QuestReward;
import fr.akiramc.shared.profile.modules.quest.reward.CoinReward;

import java.util.List;

public class ExempleQuest implements Quest {

    @Override
    public String getName() {
        return "ExempleQuest";
    }

    @Override
    public String getDescription() {
        return "This is an exemple quest";
    }

    @Override
    public QuestReward getReward() {
        return new CoinReward(100);
    }

    @Override
    public List<Quest> getRequiredQuests() {
        return List.of();
    }
}
