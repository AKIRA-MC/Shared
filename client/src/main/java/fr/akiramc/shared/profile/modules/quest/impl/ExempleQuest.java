package fr.akiramc.shared.profile.modules.quest.impl;

import fr.akiramc.shared.profile.modules.quest.Quest;
import fr.akiramc.shared.profile.modules.quest.QuestObjective;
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
    public List<QuestObjective> getObjectives() {
        return List.of(
                new QuestObjective("objectif1", "desc objectif1"),
                new QuestObjective("objectif2", "desc objectif2")
        );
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
