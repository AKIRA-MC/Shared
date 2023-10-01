package fr.akiramc.shared.history;

import fr.akiramc.shared.history.profile.HistoryProfile;

import java.util.Collection;
import java.util.UUID;

public interface History {

    UUID getId();

    HistoryGameMode getGameMode();

    long getStartedTime();

    void setStartedTime(long startedTime);

    long getEndedTime();

    void setEndedTime(long endedTime);

    long getDuration();

    Collection<UUID> getSpectators();

    void addSpectator(UUID spectator);

    void removeSpectator(UUID spectator);

    Collection<UUID> getWinners();

    void addWinner(UUID winner);

    void removeWinner(UUID winner);

    Collection<HistoryProfile> getProfiles();

    HistoryProfile getProfile(UUID uniqueId);

    void addProfile(HistoryProfile profile);

    void removeProfile(UUID uniqueId);

}
