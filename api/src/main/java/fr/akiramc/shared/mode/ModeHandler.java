package fr.akiramc.shared.mode;

import java.util.Collection;

public interface ModeHandler {
    Collection<Mode> getModes();

    <T extends Mode> T getMode(String id);

    void addMode(Mode mode);

    void updateMode(Mode mode);

    void removeMode(Mode mode);

    void refreshModes();
}
