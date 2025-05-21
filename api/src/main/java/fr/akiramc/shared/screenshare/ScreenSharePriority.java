package fr.akiramc.shared.screenshare;

public enum ScreenSharePriority {
    HIGH("screenshare_priority.high"),
    NORMAL("screenshare_priority.normal"),
    LOW("screenshare_priority.low");

    private final String translationKey;

    ScreenSharePriority(String translationKey) {
        this.translationKey = translationKey;
    }

    public String getTranslationKey() {
        return translationKey;
    }

    public ScreenSharePriority getNext() {
        return switch (this) {
            case HIGH -> NORMAL;
            case NORMAL -> LOW;
            case LOW -> HIGH;
        };
    }
}
