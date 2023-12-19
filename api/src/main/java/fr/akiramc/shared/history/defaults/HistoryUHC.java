package fr.akiramc.shared.history.defaults;

import fr.akiramc.shared.history.History;

import java.util.UUID;

public interface HistoryUHC extends History {
    UUID getHostUniqueId();

    void setHostUniqueId(UUID hostUniqueId);

    String getGameName();

    void setGameName(String gameName);

    long getStartTime();

    void setStartTime(long startTime);

    long getEndTime();

    void setEndTime(long endTime);

    long getDuration();
}
