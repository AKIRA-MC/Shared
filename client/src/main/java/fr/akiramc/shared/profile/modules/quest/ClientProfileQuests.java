package fr.akiramc.shared.profile.modules.quest;

import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import fr.akiramc.shared.ClientAPI;
import org.jetbrains.annotations.NotNull;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ClientProfileQuests implements ProfileQuest, DataSerializable {

    private final List<Quest> availableQuests = new ArrayList<>();
    private final List<Quest> resolvedQuests = new ArrayList<>();
    private Quest activeQuest;

    private final List<String> availableQuestsIds = new ArrayList<>();
    private final List<String> resolvedQuestsIds = new ArrayList<>();
    private int availableQuestsCount = 0;
    private int resolvedQuestsCount = 0;

    @Override
    public void writeData(@NotNull ObjectDataOutput output) throws IOException {
        availableQuestsCount = availableQuestsIds.size();

        output.writeString(activeQuest.getId());
        output.writeInt(availableQuestsCount);
        output.writeInt(resolvedQuestsCount);
        for (String quest : availableQuestsIds) {
            output.writeString(quest);
        }
        for (String quest : resolvedQuestsIds) {
            output.writeString(quest);
        }
    }

    @Override
    public void readData(@NotNull ObjectDataInput input) throws IOException {
        activeQuest = ClientAPI.getInstance().getQuestHandler().getQuestById(input.readString());
        availableQuestsCount = input.readInt();
        resolvedQuestsCount = input.readInt();
        for (int i = 0; i < availableQuestsCount; i++) {
            availableQuestsIds.add(input.readString());
        }
        for (int i = 0; i < resolvedQuestsCount; i++) {
            resolvedQuestsIds.add(input.readString());
        }
    }

    @Override
    public Quest getActiveQuest() {
        return activeQuest;
    }

    @Override
    public void setActiveQuest(Quest quest) {
        this.activeQuest = quest;
    }

    @Override
    public List<Quest> getAvailableQuests() {
        return availableQuests;
    }

    @Override
    public List<Quest> getResolvedQuests() {
        return resolvedQuests;
    }

    @Override
    public boolean hasResolvedQuest(Quest quest) {
        for (Quest q : getResolvedQuests()) {
            if (q.getId().equals(quest.getId())) {
                return true;
            }
        }
        return false;
    }
}
