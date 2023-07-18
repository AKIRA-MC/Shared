package fr.rhodless.shared.profile.modules.block;

import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import fr.rhodless.shared.util.ObjectDataHelper;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class ClientProfileBlocks implements ProfileBlocks, DataSerializable {
    private final List<String> ignoredPlayers = new ArrayList<>();

    @Override
    public Collection<String> getIgnoredPlayers() {
        return Collections.unmodifiableCollection(ignoredPlayers);
    }

    @Override
    public boolean isIgnored(String ignoredPlayer) {
        return ignoredPlayers.stream().anyMatch(s -> s.equalsIgnoreCase(ignoredPlayer));
    }

    @Override
    public void addIgnored(String ignoredPlayer) {
        ignoredPlayers.add(ignoredPlayer);
    }

    @Override
    public void removeIgnored(String ignoredPlayer) {
        ignoredPlayers.removeIf(s -> s.equalsIgnoreCase(ignoredPlayer));
    }

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        output.writeInt(ignoredPlayers.size());
        for (String ignoredPlayer : ignoredPlayers) {
            ObjectDataHelper.writeString(output, ignoredPlayer);
        }
    }

    @Override
    public void readData(ObjectDataInput input) throws IOException {
        int size = input.readInt();
        for (int i = 0; i < size; i++) {
            ignoredPlayers.add(ObjectDataHelper.readString(input));
        }
    }
}
