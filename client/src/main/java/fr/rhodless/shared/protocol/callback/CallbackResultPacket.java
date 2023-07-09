package fr.rhodless.shared.protocol.callback;

import fr.rhodless.shared.protocol.Packet;
import fr.rhodless.shared.protocol.PacketMeta;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.util.UUID;

/**
 * @author Hugo
 */
@Getter
@NoArgsConstructor
@AllArgsConstructor
@PacketMeta(packetId = 10)
public class CallbackResultPacket extends Packet {
    private UUID callbackId;
    private String data;

    @Override
    public void write(DataOutput output) throws IOException {
        output.writeLong(callbackId.getMostSignificantBits());
        output.writeLong(callbackId.getLeastSignificantBits());

        writeString(output, data);
    }

    @Override
    public void read(DataInput input) throws IOException {
        callbackId = new UUID(input.readLong(), input.readLong());
        data = readString(input);
    }
}
