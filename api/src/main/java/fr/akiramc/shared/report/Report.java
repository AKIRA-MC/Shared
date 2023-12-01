package fr.akiramc.shared.report;

import java.util.UUID;

public interface Report {
    UUID getUniqueId();

    UUID getReporter();

    UUID getReported();

    String getReason();

    long getCreationTime();
}
