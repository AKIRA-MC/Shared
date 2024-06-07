package fr.akiramc.shared.profile.modules.settings;

public interface ProfileSettings {
    /**
     * @return The current messages settings of the profile
     */
    MessagesSettings getMessagesSettings();

    /**
     * @param messagesSettings The messages settings to set
     */
    void setMessagesSettings(MessagesSettings messagesSettings);

    /**
     * @return If the player has enabled the join announcement on lobbies
     */
    boolean isJoinAnnouncement();

    /**
     * @param joinAnnouncement The join announcement to set
     */
    void setJoinAnnouncement(boolean joinAnnouncement);

    /**
     * @return If the player has enabled the friend requests
     */
    boolean isFriendRequests();

    /**
     * @param friendRequests The friend requests to set
     */
    void setFriendRequests(boolean friendRequests);

    /**
     * @return If the player has enabled notifications
     */
    boolean isNotifications();

    /**
     * @param notifications The notifications to set
     */
    void setNotifications(boolean notifications);

    /**
     * @return If the player has enabled the game notifications
     */
    boolean isGameNotifications();

    /**
     * @param gameNotifications The game notifications to set
     */
    void setGameNotifications(boolean gameNotifications);

    /**
     * @return The current visibility settings of the profile
     */
    VisibilitySettings getVisibilitySettings();

    /**
     * @param visibilitySettings The visibility settings to set
     */
    void setVisibilitySettings(VisibilitySettings visibilitySettings);
}
