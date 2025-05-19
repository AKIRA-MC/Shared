package fr.akiramc.shared.mode.impl.uhc;

import fr.akiramc.shared.mode.Mode;

import java.util.Collection;
import java.util.List;

public interface UHCMode extends Mode {
    Collection<WorldType> getWorldTypes();

    void addWorldType(WorldType worldType);

    void removeWorldType(WorldType worldType);
}
