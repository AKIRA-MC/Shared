package fr.akiramc.shared.history.defaults;

import fr.akiramc.shared.history.History;

import java.util.Collection;
import java.util.UUID;

public interface UHCHistory extends History {

    UUID getHostId();

    void setHostId(UUID hostId);

    Collection<UUID> getCoHosts();

    void addCoHost(UUID coHost);

    void removeCoHost(UUID coHost);

}
