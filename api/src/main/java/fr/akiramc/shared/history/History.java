package fr.akiramc.shared.history;

import java.util.Collection;
import java.util.UUID;

public interface History {

    UUID getId();

    long getStartedTime();

    void setStartedTime(long startedTime);

    long getEndedTime();

    void setEndedTime(long endedTime);

    Collection<UUID> getSpectators();

    void addSpectator(UUID spectator);

    void removeSpectator(UUID spectator);

    Collection<HistoryProfile> getProfiles();

    HistoryProfile getProfile(UUID uniqueId);

    void addProfile(HistoryProfile profile);

    void removeProfile(UUID uniqueId);
}
