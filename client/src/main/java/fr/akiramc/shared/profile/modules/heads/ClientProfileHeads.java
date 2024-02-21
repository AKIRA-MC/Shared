package fr.akiramc.shared.profile.modules.heads;

import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import fr.akiramc.shared.util.ObjectDataHelper;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.io.IOException;
import java.util.*;

@Getter
@NoArgsConstructor
public class ClientProfileHeads implements ProfileHeads, DataSerializable {
    private final Map<String, List<ClientHeadData>> foundHeads = new HashMap<>();

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        output.writeInt(foundHeads.size());
        for (Map.Entry<String, List<ClientHeadData>> entry : foundHeads.entrySet()) {
            ObjectDataHelper.writeString(output, entry.getKey());
            output.writeInt(entry.getValue().size());
            for (ClientHeadData head : entry.getValue()) {
                head.writeData(output);
            }
        }
    }

    @Override
    public void readData(ObjectDataInput input) throws IOException {
        int size = input.readInt();
        for (int i = 0; i < size; i++) {
            String eventId = ObjectDataHelper.readString(input);
            int headSize = input.readInt();
            for (int j = 0; j < headSize; j++) {
                ClientHeadData head = new ClientHeadData();
                head.readData(input);
                addFoundHead(eventId, head);
            }
        }
    }

    @Override
    public Collection<HeadData> getFoundHeads(String eventId) {
        return Collections.unmodifiableCollection(foundHeads.getOrDefault(eventId, new ArrayList<>()));
    }

    @Override
    public void addFoundHead(String eventId, HeadData head) {
        if (!foundHeads.containsKey(eventId)) {
            foundHeads.put(eventId, new ArrayList<>());
        }

        foundHeads.get(eventId).add((ClientHeadData) head);
    }

    @Override
    public void removeFoundHead(String eventId, HeadData head) {
        if (!foundHeads.containsKey(eventId)) {
            foundHeads.put(eventId, new ArrayList<>());
        }

        if (foundHeads.containsKey(eventId)) {
            foundHeads.get(eventId).remove((ClientHeadData) head);
        }
    }

    @Override
    public HeadData getHead(String eventId, int headId) {
        for (ClientHeadData head : foundHeads.getOrDefault(eventId, new ArrayList<>())) {
            if (head.getId() == headId) {
                return head;
            }
        }
        return null;
    }
}
