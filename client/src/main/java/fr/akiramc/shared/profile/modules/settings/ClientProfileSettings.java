package fr.akiramc.shared.profile.modules.settings;

import com.hazelcast.nio.ObjectDataInput;
import com.hazelcast.nio.ObjectDataOutput;
import com.hazelcast.nio.serialization.DataSerializable;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.IOException;
import java.util.Objects;

@Getter
@Setter
@NoArgsConstructor
public class ClientProfileSettings implements ProfileSettings, DataSerializable {
    private MessagesSettings messagesSettings = MessagesSettings.EVERYONE;
    private VisibilitySettings visibilitySettings = VisibilitySettings.EVERYONE;

    private boolean joinAnnouncement = true;
    private boolean friendRequests = true;
    private boolean notifications = true;
    private boolean gameNotifications = true;

    @Override
    public void writeData(ObjectDataOutput output) throws IOException {
        output.writeByte(messagesSettings.ordinal());
        output.writeByte(visibilitySettings.ordinal());

        output.writeBoolean(joinAnnouncement);
        output.writeBoolean(friendRequests);
        output.writeBoolean(notifications);
        output.writeBoolean(gameNotifications);
    }

    @Override
    public void readData(ObjectDataInput input) throws IOException {
        messagesSettings = MessagesSettings.values()[input.readByte()];
        visibilitySettings = VisibilitySettings.values()[input.readByte()];

        joinAnnouncement = input.readBoolean();
        friendRequests = input.readBoolean();
        notifications = input.readBoolean();
        gameNotifications = input.readBoolean();
    }

    @Override
    public VisibilitySettings getVisibilitySettings() {
        return Objects.requireNonNullElse(this.visibilitySettings, VisibilitySettings.EVERYONE);
    }
}
