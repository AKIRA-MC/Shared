package fr.rhodless.shared.rabbitmq.callback;

import fr.rhodless.shared.rabbitmq.Packet;
import fr.rhodless.shared.rabbitmq.PacketMeta;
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
    public void write(DataOutput input) throws IOException {
        input.writeLong(callbackId.getMostSignificantBits());
        input.writeLong(callbackId.getLeastSignificantBits());

        writeString(input, data);
    }

    @Override
    public void read(DataInput input) throws IOException {
        callbackId = new UUID(input.readLong(), input.readLong());
        data = readString(input);
    }
}
