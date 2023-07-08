package fr.rhodless.shared.profile.modules.settings;

import fr.rhodless.shared.profile.modules.settings.MessagesSettings;
import fr.rhodless.shared.profile.modules.settings.ProfileSettings;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class ClientProfileSettings implements ProfileSettings {
    private MessagesSettings messagesSettings = MessagesSettings.EVERYONE;
    private boolean messagesSound = true;
    private boolean friendRequests = true;
    private boolean notifications = true;
    private boolean gameNotifications = true;
}
