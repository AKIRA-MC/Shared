package fr.akiramc.shared.profile.modules.inventory;

import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import lombok.Getter;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@Getter
public class ClientProfileInventory implements ProfileInventory, DataSerializable {
    private final Map<Integer, Integer> jumpForceInventory = new HashMap<>();

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        output.writeInt(jumpForceInventory.size());
        for (Map.Entry<Integer, Integer> entry : jumpForceInventory.entrySet()) {
            Integer integer = entry.getKey();
            Integer integer2 = entry.getValue();

            output.writeInt(integer);
            output.writeInt(integer2);
        }
    }

    @Override
    public void readData(ObjectDataInput input) throws IOException {
        int size = input.readInt();
        for (int i = 0; i < size; i++) {
            Integer integer = input.readInt();
            Integer integer2 = input.readInt();

            jumpForceInventory.put(integer, integer2);
        }
    }
}
