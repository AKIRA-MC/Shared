package fr.akiramc.shared.profile.modules.settings;

public enum VisibilitySettings {
    EVERYONE,
    FRIENDS,
    NOBODY;

    public VisibilitySettings next() {
        return values()[(ordinal() + 1) % values().length];
    }
}
