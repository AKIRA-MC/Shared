package fr.akiramc.shared.history.defaults;

import fr.akiramc.shared.history.History;

public interface HistoryMG extends History {
    long getStartTime();

    void setStartTime(long startTime);

    long getEndTime();

    void setEndTime(long endTime);

    long getDuration();
}
