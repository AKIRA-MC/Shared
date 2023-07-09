package fr.rhodless.shared.profile.modules.settings;

import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;

@Getter
@Setter
@NoArgsConstructor
public class ClientProfileSettings implements ProfileSettings, DataSerializable {
    private MessagesSettings messagesSettings = MessagesSettings.EVERYONE;
    private boolean messagesSound = true;
    private boolean friendRequests = true;
    private boolean notifications = true;
    private boolean gameNotifications = true;

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        writeNormalData(output);
    }

    public void writeNormalData(DataOutput output) throws IOException {
        output.writeByte(messagesSettings.ordinal());
        output.writeBoolean(messagesSound);
        output.writeBoolean(friendRequests);
        output.writeBoolean(notifications);
        output.writeBoolean(gameNotifications);
    }

    @Override
    public void readData(ObjectDataInput input) throws IOException {
        readNormalData(input);
    }

    public void readNormalData(DataInput input) throws IOException {
        messagesSettings = MessagesSettings.values()[input.readByte()];
        messagesSound = input.readBoolean();
        friendRequests = input.readBoolean();
        notifications = input.readBoolean();
        gameNotifications = input.readBoolean();
    }
}
