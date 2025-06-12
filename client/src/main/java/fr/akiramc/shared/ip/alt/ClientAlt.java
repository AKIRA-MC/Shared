package fr.akiramc.shared.ip.alt;

import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import fr.akiramc.shared.ip.ClientIP;
import fr.akiramc.shared.ip.IP;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.IOException;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
public class ClientAlt implements Alt, DataSerializable {
    private UUID targetId;
    private long date = System.currentTimeMillis();
    private int count = 0;
    private ClientIP linkedIp;

    private boolean unlinked = false;
    private UUID unlinkedBy = null;
    private long unlinkedDate = -1;

    public ClientAlt(UUID targetId, ClientIP linkedIp) {
        this.targetId = targetId;
        this.linkedIp = linkedIp;
    }

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        output.writeLong(targetId.getMostSignificantBits());
        output.writeLong(targetId.getLeastSignificantBits());
        output.writeLong(date);
        output.writeInt(count);

        ClientIP clientIP = linkedIp;
        clientIP.writeData(output);

        output.writeBoolean(unlinked);
        output.writeLong(unlinkedBy == null ? 0 : unlinkedBy.getMostSignificantBits());
        output.writeLong(unlinkedBy == null ? 0 : unlinkedBy.getLeastSignificantBits());
        output.writeLong(unlinkedDate);
    }

    @Override
    public void readData(ObjectDataInput input) throws IOException {
        targetId = new UUID(input.readLong(), input.readLong());
        date = input.readLong();
        count = input.readInt();

        linkedIp = new ClientIP();
        linkedIp.readData(input);

        unlinked = input.readBoolean();
        long unlinkedByMost = input.readLong();
        long unlinkedByLeast = input.readLong();
        unlinkedBy = (unlinkedByMost == 0 && unlinkedByLeast == 0) ? null : new UUID(unlinkedByMost, unlinkedByLeast);
        unlinkedDate = input.readLong();
    }

    @Override
    public void setLinkedIp(IP linkedIp) {
        this.linkedIp = (ClientIP) linkedIp;
    }
}
