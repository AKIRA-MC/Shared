package fr.akiramc.shared.profile.modules.settings;

public interface ProfileSettings {
    MessagesSettings getMessagesSettings();

    void setMessagesSettings(MessagesSettings messagesSettings);

    boolean isJoinAnnouncement();

    void setJoinAnnouncement(boolean joinAnnouncement);

    boolean isFriendRequests();

    void setFriendRequests(boolean friendRequests);

    boolean isNotifications();

    void setNotifications(boolean notifications);

    boolean isGameNotifications();

    void setGameNotifications(boolean gameNotifications);

    VisibilitySettings getVisibilitySettings();

    void setVisibilitySettings(VisibilitySettings visibilitySettings);
}
