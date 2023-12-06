package fr.akiramc.shared.history.data;

import fr.akiramc.shared.history.History;

import java.util.UUID;

public interface HistoryData<T extends History> {

    UUID getId();

    long getTime();

    T getHistory();
}
