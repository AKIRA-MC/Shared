package fr.akiramc.shared.profile.modules.lootbox;

import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import fr.akiramc.shared.util.ObjectDataHelper;

import java.io.IOException;
import java.util.UUID;

public class ClientLootBox implements LootBox, DataSerializable {

    private UUID uniqueId = UUID.randomUUID();
    private long receivedAt = System.currentTimeMillis();
    private LootBoxType type;
    private LootBoxRarity rarity = LootBoxRarity.DEFAULT;

    public ClientLootBox() {
    }

    public ClientLootBox(LootBoxType type, LootBoxRarity rarity) {
        this.type = type;
        this.rarity = rarity;
    }

    @Override
    public UUID getUniqueId() {
        return uniqueId;
    }

    @Override
    public long getReceivedAt() {
        return receivedAt;
    }

    @Override
    public LootBoxType getType() {
        return type;
    }

    @Override
    public LootBoxRarity getRarity() {
        return rarity;
    }

    @Override
    public void writeData(ObjectDataOutput objectDataOutput) throws IOException {
        ObjectDataHelper.writeUUID(objectDataOutput, uniqueId);
        objectDataOutput.writeLong(receivedAt);
        ObjectDataHelper.writeString(objectDataOutput, type.name());
        ObjectDataHelper.writeString(objectDataOutput, rarity.name());
    }

    @Override
    public void readData(ObjectDataInput objectDataInput) throws IOException {
        uniqueId = ObjectDataHelper.readUUID(objectDataInput);
        receivedAt = objectDataInput.readLong();
        type = LootBoxType.valueOf(ObjectDataHelper.readString(objectDataInput));
        rarity = LootBoxRarity.valueOf(ObjectDataHelper.readString(objectDataInput));
    }

}
