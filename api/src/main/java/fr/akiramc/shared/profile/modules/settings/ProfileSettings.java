package fr.akiramc.shared.profile.modules.settings;

/**
 * This interface is used to define the settings of a profile.
 */
public interface ProfileSettings {
    /**
     * Returns the current messages settings of the profile.
     *
     * @return The current messages settings of the profile
     */
    MessagesSettings getMessagesSettings();

    /**
     * Sets the messages settings of the profile.
     *
     * @param messagesSettings The messages settings to set
     */
    void setMessagesSettings(MessagesSettings messagesSettings);

    /**
     * Returns if the player has enabled the join announcement on lobbies.
     *
     * @return If the player has enabled the join announcement on lobbies
     */
    boolean isJoinAnnouncement();

    /**
     * Sets the join announcement on lobbies.
     *
     * @param joinAnnouncement The join announcement to set
     */
    void setJoinAnnouncement(boolean joinAnnouncement);

    /**
     * Returns if the player has enabled the friend requests.
     *
     * @return If the player has enabled the friend requests
     */
    boolean isFriendRequests();

    /**
     * Sets the friend requests.
     *
     * @param friendRequests The friend requests to set
     */
    void setFriendRequests(boolean friendRequests);

    /**
     * Returns if the player has enabled notifications.
     *
     * @return If the player has enabled notifications
     */
    boolean isNotifications();

    /**
     * Sets the notifications.
     *
     * @param notifications The notifications to set
     */
    void setNotifications(boolean notifications);

    /**
     * Sets the game notifications.
     *
     * @return If the player has enabled the game notifications
     */
    boolean isGameNotifications();

    /**
     * Sets the game notifications.
     *
     * @param gameNotifications The game notifications to set
     */
    void setGameNotifications(boolean gameNotifications);

    /**
     * Returns the current visibility settings of the profile.
     *
     * @return The current visibility settings of the profile
     */
    VisibilitySettings getVisibilitySettings();

    /**
     * Sets the visibility settings of the profile.
     *
     * @param visibilitySettings The visibility settings to set
     */
    void setVisibilitySettings(VisibilitySettings visibilitySettings);
}
