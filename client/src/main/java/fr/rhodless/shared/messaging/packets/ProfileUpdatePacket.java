package fr.rhodless.shared.messaging.packets;

import fr.rhodless.shared.profile.ClientProfile;
import fr.rhodless.shared.protocol.Packet;
import fr.rhodless.shared.protocol.PacketMeta;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;

@Getter
@AllArgsConstructor
@NoArgsConstructor
@PacketMeta(packetId = 1)
public class ProfileUpdatePacket extends Packet {
    private ClientProfile clientProfile;

    @Override
    public void write(DataOutput output) throws IOException {
        clientProfile.writeNormalData(output);
    }

    @Override
    public void read(DataInput input) throws IOException {
        clientProfile = new ClientProfile();
        clientProfile.readNormalData(input);
    }
}
