package fr.akiramc.shared.history.list;

import com.google.gson.annotations.Expose;
import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import fr.akiramc.shared.history.ClientHistory;
import fr.akiramc.shared.history.HistoryGameMode;
import fr.akiramc.shared.history.defaults.UHCHistory;
import fr.akiramc.shared.util.ObjectDataHelper;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.IOException;
import java.util.*;

@Getter
@Setter
@NoArgsConstructor
public class ClientUHCHistory extends ClientHistory implements UHCHistory, DataSerializable {

    @Expose
    private String gameName;

    @Expose
    private UUID hostId;

    @Expose
    private final Set<UUID> coHosts = new HashSet<>();

    public ClientUHCHistory(UUID hostId, HistoryGameMode gameMode, long startedTime, long endedTime) {
        super(UUID.randomUUID(), gameMode, startedTime, endedTime);
        this.hostId = hostId;
    }

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        super.writeData(output);

        output.writeLong(hostId.getMostSignificantBits());
        output.writeLong(hostId.getLeastSignificantBits());
        ObjectDataHelper.writeString(output, gameName);

        output.writeInt(coHosts.size());
        for (UUID coHost : coHosts) {
            output.writeLong(coHost.getMostSignificantBits());
            output.writeLong(coHost.getLeastSignificantBits());
        }
    }

    @Override
    public void readData(ObjectDataInput input) throws IOException {
        super.readData(input);

        hostId = new UUID(input.readLong(), input.readLong());
        gameName = ObjectDataHelper.readString(input);

        coHosts.clear();
        int coHostsSize = input.readInt();
        for (int i = 0; i < coHostsSize; i++) {
            coHosts.add(new UUID(input.readLong(), input.readLong()));
        }
    }

    @Override
    public Collection<UUID> getCoHosts() {
        return Collections.unmodifiableCollection(coHosts);
    }

    @Override
    public void addCoHost(UUID coHost) {
        this.coHosts.add(coHost);
    }

    @Override
    public void removeCoHost(UUID coHost) {
        this.coHosts.remove(coHost);
    }
}
