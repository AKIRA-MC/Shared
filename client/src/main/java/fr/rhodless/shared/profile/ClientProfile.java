package fr.rhodless.shared.profile;

import com.google.gson.annotations.Expose;
import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import fr.rhodless.shared.profile.modules.ranks.ClientProfileRanks;
import fr.rhodless.shared.profile.modules.settings.ClientProfileSettings;
import fr.rhodless.shared.util.ObjectDataHelper;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ClientProfile implements Profile, DataSerializable {
    @Expose
    private UUID _id;

    @Expose
    private String name;

    @Expose
    private ClientProfileSettings settings = new ClientProfileSettings();

    @Expose
    private ClientProfileRanks ranks = new ClientProfileRanks();

    @Expose
    private long lastSeen = -1L;

    @Expose
    private long firstSeen = -1L;

    @Expose
    private long playTime = -1L;

    @Expose
    private int coins = 2000;

    @Expose
    private int hosts = 0;

    @Override
    public UUID getUniqueId() {
        return _id;
    }

    public ClientProfile(UUID uniqueId, String name) {
        this._id = uniqueId;
        this.name = name;
    }

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        writeNormalData(output);
    }

    public void writeNormalData(DataOutput output) throws IOException {
        output.writeLong(_id.getMostSignificantBits());
        output.writeLong(_id.getLeastSignificantBits());

        ObjectDataHelper.writeString(output, name);

        settings.writeNormalData(output);
        ranks.writeNormalData(output);

        output.writeLong(lastSeen);
        output.writeLong(firstSeen);
        output.writeLong(playTime);
        output.writeInt(coins);
        output.writeInt(hosts);
    }

    @Override
    public void readData(ObjectDataInput input) throws IOException {
        readNormalData(input);
    }

    public void readNormalData(DataInput input) throws IOException {
        _id = new UUID(input.readLong(), input.readLong());

        name = ObjectDataHelper.readString(input);

        settings.readNormalData(input);
        ranks.readNormalData(input);

        lastSeen = input.readLong();
        firstSeen = input.readLong();
        playTime = input.readLong();
        coins = input.readInt();
        hosts = input.readInt();
    }
}
