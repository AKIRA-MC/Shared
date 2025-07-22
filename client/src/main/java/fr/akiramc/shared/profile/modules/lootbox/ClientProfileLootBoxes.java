package fr.akiramc.shared.profile.modules.lootbox;

import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class ClientProfileLootBoxes implements ProfileLootBoxes, DataSerializable {

    private final Map<UUID, ClientLootBox> lootBoxes = new HashMap<>();

    @Override
    public Map<UUID, ClientLootBox> getLootBoxes() {
        return lootBoxes;
    }

    @Override
    public boolean addLootBox(LootBox lootBox) {
        if(!(lootBox instanceof ClientLootBox clientLootBox))
            throw new IllegalArgumentException("LootBox must be an instance of ClientLootBox");
        return lootBoxes.putIfAbsent(lootBox.getUniqueId(), clientLootBox) == null;
    }

    @Override
    public boolean removeLootBox(UUID uniqueId) {
        return lootBoxes.remove(uniqueId) != null;
    }

    @Override
    public boolean hasLootBox(UUID uniqueId) {
        return lootBoxes.containsKey(uniqueId);
    }

    @Override
    public void writeData(ObjectDataOutput objectDataOutput) throws IOException {
        objectDataOutput.writeInt(lootBoxes.size());
        for (ClientLootBox lootBox : lootBoxes.values())
            lootBox.writeData(objectDataOutput);
    }

    @Override
    public void readData(ObjectDataInput objectDataInput) throws IOException {
        int size = objectDataInput.readInt();
        for (int i = 0; i < size; i++) {
            ClientLootBox lootBox = new ClientLootBox();
            lootBox.readData(objectDataInput);
            lootBoxes.put(lootBox.getUniqueId(), lootBox);
        }
    }
}
