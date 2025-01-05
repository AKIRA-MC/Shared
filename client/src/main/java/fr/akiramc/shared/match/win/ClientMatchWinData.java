package fr.akiramc.shared.match.win;

import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import fr.akiramc.shared.util.ObjectDataHelper;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.IOException;
import java.util.*;

@Getter
@Setter
@NoArgsConstructor
public class ClientMatchWinData implements MatchWinData, DataSerializable {
    private String teamName = null;
    private final List<UUID> winners = new ArrayList<>();

    @Override
    public Collection<UUID> getWinners() {
        return Collections.unmodifiableCollection(winners);
    }

    @Override
    public void addWinner(UUID winner) {
        if (!winners.contains(winner)) {
            winners.add(winner);
        }
    }

    @Override
    public void removeWinner(UUID winner) {
        winners.remove(winner);
    }

    @Override
    public void addAllWinners(Set<UUID> winners) {
        this.winners.addAll(winners);
    }

    @Override
    public boolean hasTeam() {
        return teamName != null;
    }

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        output.writeInt(winners.size());
        for (UUID winner : winners) {
            output.writeLong(winner.getMostSignificantBits());
            output.writeLong(winner.getLeastSignificantBits());
        }

        ObjectDataHelper.writeString(output, teamName == null ? "$undefined" : teamName);
    }

    @Override
    public void readData(ObjectDataInput input) throws IOException {
        int size = input.readInt();
        for (int i = 0; i < size; i++) {
            winners.add(new UUID(input.readLong(), input.readLong()));
        }

        String teamName = ObjectDataHelper.readString(input);
        this.teamName = teamName.equals("$undefined") ? null : teamName;
    }
}
