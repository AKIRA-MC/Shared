package fr.akiramc.shared.profile.modules.settings;

/**
 * This enum is used to define the messages settings of a profile.
 */
public enum MessagesSettings {
    /**
     * Everyone can send messages to the profile
     */
    EVERYONE,
    /**
     * Only friends with the profile can send messages to the profile
     */
    FRIENDS,
    /**
     * Nobody can send messages to the profile
     */
    NOBODY;

    /**
     * This method will return the next {@link MessagesSettings} in the list.
     * If the current {@link MessagesSettings} is the last one, it will return the first one.
     *
     * @return The next MessagesSettings
     */
    public MessagesSettings next() {
        return values()[(ordinal() + 1) % values().length];
    }
}
