package fr.akiramc.shared.errata.alert.wrapper;

import com.github.retrooper.packetevents.util.Vector3d;
import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import fr.akiramc.shared.util.ObjectDataHelper;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.IOException;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class WrapperErrataUser implements DataSerializable {
    private UUID uniqueId;

    private String clientBrand;

    private double currentClicksPerSecond;

    private double highestClicksPerSecond;

    private int ping;

    private int averagePing;

    private int versionId;

    private String versionName;

    private String gameMode;

    private boolean flying;

    private Vector3d position;

    private String worldName;

    private int ticksExisted;

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        output.writeLong(uniqueId.getMostSignificantBits());
        output.writeLong(uniqueId.getLeastSignificantBits());
        ObjectDataHelper.writeString(output, clientBrand);
        output.writeDouble(currentClicksPerSecond);
        output.writeDouble(highestClicksPerSecond);
        output.writeInt(ping);
        output.writeInt(averagePing);
        output.writeInt(versionId);
        ObjectDataHelper.writeString(output, versionName);
        ObjectDataHelper.writeString(output, gameMode);
        output.writeBoolean(flying);

        output.writeDouble(position.getX());
        output.writeDouble(position.getY());
        output.writeDouble(position.getZ());
        ObjectDataHelper.writeString(output, worldName);

        output.writeInt(ticksExisted);
    }

    @Override
    public void readData(ObjectDataInput input) throws IOException {
        uniqueId = new UUID(input.readLong(), input.readLong());
        clientBrand = ObjectDataHelper.readString(input);
        currentClicksPerSecond = input.readDouble();
        highestClicksPerSecond = input.readDouble();
        ping = input.readInt();
        averagePing = input.readInt();
        versionId = input.readInt();
        versionName = ObjectDataHelper.readString(input);
        gameMode = ObjectDataHelper.readString(input);
        flying = input.readBoolean();

        double x = input.readDouble();
        double y = input.readDouble();
        double z = input.readDouble();
        position = new Vector3d(x, y, z);
        worldName = ObjectDataHelper.readString(input);

        ticksExisted = input.readInt();
    }
}
