package fr.akiramc.shared.mode.impl;

import fr.akiramc.shared.mode.ClientMode;
import fr.akiramc.shared.mode.impl.uhc.UHCMode;
import fr.akiramc.shared.mode.impl.uhc.WorldType;
import lombok.Getter;
import lombok.Setter;

import java.util.*;

@Getter
@Setter
public class ClientUHCMode extends ClientMode implements UHCMode {
    private Set<WorldType> worldTypes = new HashSet<>();

    public ClientUHCMode() {
    }

    public ClientUHCMode(String id, String name, String type) {
        super(id, name, type);
    }

    @Override
    public void addWorldType(WorldType worldType) {
        if (worldTypes.contains(worldType)) {
            return;
        }
        worldTypes.add(worldType);
    }

    @Override
    public void removeWorldType(WorldType worldType) {
        if (!worldTypes.contains(worldType)) {
            return;
        }

        worldTypes.remove(worldType);
    }

    @Override
    public Collection<WorldType> getWorldTypes() {
        return Collections.unmodifiableCollection(worldTypes);
    }
}
