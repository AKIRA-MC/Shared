package fr.akiramc.shared.history;

import java.util.UUID;

public interface HistoryProfile {

    UUID getUniqueId();

    HistoryRole getRole();

    void setRole(HistoryRole role);

}
