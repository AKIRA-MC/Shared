package fr.rhodless.shared.profile.modules.settings;

public enum MessagesSettings {
    EVERYONE,
    FRIENDS,
    NOBODY;

    public MessagesSettings next() {
        return values()[(ordinal() + 1) % values().length];
    }
}
