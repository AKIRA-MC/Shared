package fr.rhodless.shared.messaging.packets;

import fr.rhodless.shared.profile.ClientProfile;
import fr.rhodless.shared.rabbitmq.Packet;
import fr.rhodless.shared.rabbitmq.PacketMeta;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;

import static fr.rhodless.shared.mongo.MongoCollection.GSON;

@Getter
@AllArgsConstructor
@NoArgsConstructor
@PacketMeta(packetId = 1)
public class ProfileUpdatePacket extends Packet {
    private ClientProfile clientProfile;

    @Override
    public void write(DataOutput output) throws IOException {
        writeString(output, GSON.toJson(clientProfile));
    }

    @Override
    public void read(DataInput input) throws IOException {
        clientProfile = GSON.fromJson(readString(input), ClientProfile.class);
    }
}
