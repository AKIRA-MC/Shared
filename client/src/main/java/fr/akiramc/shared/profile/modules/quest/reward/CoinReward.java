package fr.akiramc.shared.profile.modules.quest.reward;

import fr.akiramc.shared.profile.modules.quest.QuestReward;
import fr.akiramc.shared.profile.modules.quest.QuestRewardType;

public class CoinReward implements QuestReward {

    private final long coinAmount;

    public CoinReward(long amount) {
        this.coinAmount = amount;
    }

    @Override
    public String getName() {
        return coinAmount + " Coins";
    }

    @Override
    public String getDescription() {
        return "Gain de " + coinAmount + " Coins";
    }

    @Override
    public QuestRewardType getRewardType() {
        return QuestRewardType.COINS;
    }

    @Override
    public Object getReward() {
        return coinAmount;
    }
}
