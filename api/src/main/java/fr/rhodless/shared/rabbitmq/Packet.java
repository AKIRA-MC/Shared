package fr.rhodless.shared.rabbitmq;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

/**
 * @author Hugo
 */
public abstract class Packet {
    public abstract void write(DataOutput output) throws IOException;

    public abstract void read(DataInput input) throws IOException;

    public int getPacketId() {
        return getClass().getAnnotation(PacketMeta.class).packetId();
    }

    public void writeString(DataOutput output, String str) throws IOException {
        byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
        output.writeInt(bytes.length);
        output.write(bytes);
    }

    public String readString(DataInput input) throws IOException {
        int length = input.readInt();
        byte[] bytes = new byte[length];
        input.readFully(bytes);
        return new String(bytes, StandardCharsets.UTF_8);
    }
}
