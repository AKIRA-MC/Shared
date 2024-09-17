package fr.akiramc.shared.profile.modules.data;

import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import fr.akiramc.shared.util.ObjectDataHelper;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class ClientProfileRawData implements ProfileRawData, DataSerializable {
    private final HashMap<String, String> dataMap = new HashMap<>();

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        output.writeInt(dataMap.size());
        for (Map.Entry<String, String> entry : dataMap.entrySet()) {
            ObjectDataHelper.writeString(output, entry.getKey());
            ObjectDataHelper.writeString(output, entry.getValue());
        }
    }

    @Override
    public void readData(ObjectDataInput input) throws IOException {
        int size = input.readInt();
        for (int i = 0; i < size; i++) {
            String key = ObjectDataHelper.readString(input);
            String value = ObjectDataHelper.readString(input);
            dataMap.put(key, value);
        }
    }

    @Override
    public boolean exists(String key) {
        return dataMap.containsKey(key);
    }

    @Override
    public void set(String key, String value) {
        dataMap.put(key, value);
    }

    @Override
    public void remove(String key) {
        dataMap.remove(key);
    }

    @Override
    public String get(String key) {
        return dataMap.get(key);
    }
}
