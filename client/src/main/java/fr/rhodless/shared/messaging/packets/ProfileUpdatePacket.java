package fr.rhodless.shared.messaging.packets;

import fr.rhodless.shared.protocol.Packet;
import fr.rhodless.shared.protocol.PacketMeta;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.util.UUID;

@Getter
@AllArgsConstructor
@NoArgsConstructor
@PacketMeta(packetId = 1)
public class ProfileUpdatePacket extends Packet {
    private UUID uuid;

    @Override
    public void write(DataOutput output) throws IOException {
        output.writeLong(uuid.getMostSignificantBits());
        output.writeLong(uuid.getLeastSignificantBits());
    }

    @Override
    public void read(DataInput input) throws IOException {
        this.uuid = new UUID(input.readLong(), input.readLong());
    }
}
