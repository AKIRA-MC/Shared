package fr.akiramc.shared.profile.modules.cosmetic;

import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import fr.akiramc.shared.util.ObjectDataHelper;

import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class ClientProfileCosmetics implements ProfileCosmetics, DataSerializable {

    private final Set<String> unlocked = new HashSet<>();
    private final Map<String, String> equipped = new HashMap<>();

    @Override
    public Set<String> getUnlocked() {
        return unlocked;
    }

    @Override
    public boolean addCosmetic(String cosmetic) {
        return unlocked.add(cosmetic);
    }

    @Override
    public boolean removeCosmetic(String cosmetic) {
        return unlocked.remove(cosmetic);
    }

    @Override
    public boolean hasCosmetic(String cosmetic) {
        return unlocked.contains(cosmetic);
    }

    @Override
    public Map<String, String> getEquipped() {
        return equipped;
    }

    @Override
    public void setEquipped(String category, String cosmetic) {
        if (cosmetic == null || cosmetic.isEmpty()) {
            equipped.remove(category);
        } else {
            equipped.put(category, cosmetic);
        }
    }

    @Override
    public String getEquipped(String category) {
        return equipped.get(category);
    }

    @Override
    public void removeEquipped(String category) {
        equipped.remove(category);
    }

    @Override
    public boolean isEquipped(String category) {
        return equipped.containsKey(category) && equipped.get(category) != null;
    }

    @Override
    public void writeData(ObjectDataOutput objectDataOutput) throws IOException {

        objectDataOutput.writeInt(unlocked.size());
        for (String cosmetic : unlocked)
            ObjectDataHelper.writeString(objectDataOutput, cosmetic);

        objectDataOutput.writeInt(equipped.size());
        for (Map.Entry<String, String> entry : equipped.entrySet()) {
            ObjectDataHelper.writeString(objectDataOutput, entry.getKey());
            ObjectDataHelper.writeString(objectDataOutput, entry.getValue());
        }


    }

    @Override
    public void readData(ObjectDataInput objectDataInput) throws IOException {

        int unlockedSize = objectDataInput.readInt();
        for (int i = 0; i < unlockedSize; i++) {
            String cosmetic = ObjectDataHelper.readString(objectDataInput);
            unlocked.add(cosmetic);
        }

        int equippedSize = objectDataInput.readInt();
        for (int i = 0; i < equippedSize; i++) {
            String category = ObjectDataHelper.readString(objectDataInput);
            String cosmetic = ObjectDataHelper.readString(objectDataInput);
            equipped.put(category, cosmetic);
        }

    }

}
