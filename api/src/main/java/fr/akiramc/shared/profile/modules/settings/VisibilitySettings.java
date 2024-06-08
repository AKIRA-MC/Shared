package fr.akiramc.shared.profile.modules.settings;

/**
 * This enum is used to define the visibility settings of a profile.
 */
public enum VisibilitySettings {
    /**
     * The profile sees everyone on lobbies
     */
    EVERYONE,
    /**
     * The profile sees only friends on lobbies
     */
    FRIENDS,
    /**
     * The profile sees nobody on lobbies
     */
    NOBODY;

    /**
     * This method will return the next {@link VisibilitySettings} in the list.
     * If the current {@link VisibilitySettings} is the last one, it will return the first one.
     *
     * @return The next {@link VisibilitySettings} in the list.
     */
    public VisibilitySettings next() {
        return values()[(ordinal() + 1) % values().length];
    }
}
